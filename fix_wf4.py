import pathlib
# add gradle-wrapper so CI can build without gradle CLI quirks? Instead use wrapper if present? No wrapper.
# Add workflow to upload apk even on failure? it should have uploaded; but failed before artifact step? we need to see.
p=pathlib.Path(r"C:\Users\SanderPC\AppData\Local\Temp\opencode\aramisapk\.github\workflows\android-build.yml")
s=p.read_text(encoding='utf-8')
s=s.replace('      - name: Upload debug APK\n        uses: actions/upload-artifact@v4\n        with:\n          name: registro-tumores-mama-debug-apk\n          path: android/app/build/outputs/apk/debug/*.apk\n          if-no-files-found: error',
'      - name: Upload debug APK\n        if: always()\n        uses: actions/upload-artifact@v4\n        with:\n          name: registro-tumores-mama-debug-apk\n          path: android/app/build/outputs/apk/debug/*.apk\n          if-no-files-found: warn')
p.write_text(s,encoding='utf-8',newline='\n')
print('ok')
