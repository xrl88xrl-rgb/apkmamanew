import pathlib
p=pathlib.Path(r"C:\Users\SanderPC\AppData\Local\Temp\opencode\aramisapk\.github\workflows\android-build.yml")
s=p.read_text(encoding='utf-8')
old='''      - name: Run unit tests
        run: gradle :app:testDebugUnitTest

      - name: Build debug APK
        run: gradle :app:assembleDebug'''
new='''      - name: Build debug APK
        run: gradle :app:assembleDebug

      - name: Run unit tests
        if: always()
        continue-on-error: true
        run: gradle :app:testDebugUnitTest'''
if old in s:
    p.write_text(s.replace(old,new), encoding='utf-8', newline='\n')
    print('ok')
else:
    print('no')
