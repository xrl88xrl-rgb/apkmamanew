import pathlib, re
p = pathlib.Path(r"C:\Users\SanderPC\AppData\Local\Temp\opencode\aramisapk\android\app\build.gradle.kts")
s = p.read_text(encoding="utf-8")
s = re.sub(r'(debug \{[\s\S]*?buildConfigField\("String", "BASE_URL", )"[^"]+"',
           r'\1"http://192.168.1.107/tmama/"', s, count=1)
p.write_text(s, encoding="utf-8", newline="\n")
print("ok")
