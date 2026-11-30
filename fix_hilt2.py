from pathlib import Path
p = Path(r"C:\Users\SanderPC\AppData\Local\Temp\opencode\aramisapk\android\gradle\libs.versions.toml")
s = p.read_text(encoding="utf-8")
s = s.replace('hilt = { id = "com.google.dagger", name = "dagger-hilt-android-gradle-plugin", version.ref = "hilt" }',
              'hilt = { id = "com.google.dagger.hilt.android", version.ref = "hilt" }')
p.write_text(s, encoding="utf-8", newline="\n")
print("ok")
