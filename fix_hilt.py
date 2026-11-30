from pathlib import Path
p = Path(r"D:\mama\android\gradle\libs.versions.toml")
s = p.read_text(encoding="utf-8")
old = 'hilt = { id = "com.google.dagger", name = "dagger-hilt-android-gradle-plugin", version.ref = "hilt" }'
new = 'hilt = { id = "com.google.dagger.hilt.android", version.ref = "hilt" }'
if old in s:
    p.write_text(s.replace(old, new), encoding="utf-8", newline="\n")
    print("fixed")
else:
    print("not-found")
