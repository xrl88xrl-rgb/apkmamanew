package com.oncologia.tumormama.di

import android.content.Context
import android.content.SharedPreferences
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.security.crypto.EncryptedSharedPreferences
import androidx.security.crypto.MasterKey
import androidx.sqlite.db.SupportSQLiteDatabase
import com.oncologia.tumormama.data.local.LocalSeedInitializer
import com.oncologia.tumormama.data.local.dao.PacienteDao
import com.oncologia.tumormama.data.local.dao.UsuarioDao
import com.oncologia.tumormama.data.local.db.TumorMamaDatabase
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.launch
import javax.inject.Provider
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object DatabaseModule {

    @Provides
    @Singleton
    fun provideEncryptedSharedPreferences(
        @ApplicationContext context: Context
    ): SharedPreferences {
        val masterKey = MasterKey.Builder(context)
            .setKeyScheme(MasterKey.KeyScheme.AES256_GCM)
            .build()
        return EncryptedSharedPreferences.create(
            context,
            "tumor_mama_secure_prefs",
            masterKey,
            EncryptedSharedPreferences.PrefKeyEncryptionScheme.AES256_SIV,
            EncryptedSharedPreferences.PrefValueEncryptionScheme.AES256_GCM
        )
    }

    @Provides
    @Singleton
    fun provideDatabase(
        @ApplicationContext context: Context,
        seedInitializerProvider: Provider<LocalSeedInitializer>
    ): TumorMamaDatabase {
        lateinit var db: TumorMamaDatabase
        db = Room.databaseBuilder(context, TumorMamaDatabase::class.java, "tumor_mama_local.db")
            .fallbackToDestructiveMigration()
            .addCallback(object : RoomDatabase.Callback() {
                override fun onCreate(dbSqlite: SupportSQLiteDatabase) {
                    super.onCreate(dbSqlite)
                    CoroutineScope(SupervisorJob() + Dispatchers.IO).launch {
                        seedInitializerProvider.get().seedIfNeeded()
                    }
                }
                override fun onOpen(dbSqlite: SupportSQLiteDatabase) {
                    super.onOpen(dbSqlite)
                    CoroutineScope(SupervisorJob() + Dispatchers.IO).launch {
                        seedInitializerProvider.get().seedIfNeeded()
                    }
                }
            })
            .build()
        return db
    }

    @Provides
    fun provideUsuarioDao(db: TumorMamaDatabase): UsuarioDao = db.usuarioDao()

    @Provides
    fun providePacienteDao(db: TumorMamaDatabase): PacienteDao = db.pacienteDao()
}
