import pathlib
root = pathlib.Path(r"C:\Users\SanderPC\AppData\Local\Temp\opencode\aramisapk\android")
repls = {
"Estimaci��n de apoyo e investigaci��n; no sustituye el juicio cl��nico.":"Estimación de apoyo e investigación; no sustituye el juicio clínico.",
"Tama��o tomado del ultrasonido; el NPI usa el tama��o patol��gico.":"Tamaño tomado del ultrasonido; el NPI usa el tamaño patológico.",
"Tama��o tumoral (pt_tamano_mm o diǭmetros de ultrasonido)":"Tamaño tumoral (pt_tamano_mm o diámetros de ultrasonido)",
"infiltraci��n axilar":"infiltración axilar",
"Grado histol��gico (grado_histologico o diferenciaci��n + pleomorfismo + ��ndice mit��tico)":"Grado histológico (grado_histologico o diferenciación + pleomorfismo + índice mitótico)",
"cirug��a primaria":"cirugía primaria",
"estimaci��n no incorpora el beneficio espec��fico":"estimación no incorpora el beneficio específico",
"no se aplic�� ajuste por subtipo":"no se aplicó ajuste por subtipo",
"�?ndice Ki-67":"Índice Ki-67",
"Invasi��n linfovascular":"Invasión linfovascular",
"Permeaci��n linfǭtica/vascular: S��":"Permeación linfática/vascular: Sí",
"Extensi��n extracapsular":"Extensión extracapsular",
"Mǭrgenes quirǧrgicos":"Márgenes quirúrgicos",
"a��os (< 35)":"años (< 35)",
"a��os (35�?"39)":"años (35-39)",
"se limit�� al tope mǭximo de 3,0":"se limitó al tope máximo de 3,0",
'"S��"':'"Sí"',
"Luc��a":"Lucía",
"R��os":"Ríos",
"Sol��s":"Solís",
"D��az":"Díaz",
"Tama��o":"Tamaño",
"��ndice":"Índice",
"Patolog��a":"Patología",
"Cirug��a":"Cirugía",
"tama��o":"tamaño",
"patol��gico":"patológico",
"diǭmetros":"diámetros",
"infiltraci��n":"infiltración",
"ǭndice":"Índice",
"mit��tico":"mitótico","diferenciaci��n":"diferenciación","cirug��a":"cirugía","Mǭrgenes":"Márgenes","quirǧrgicos":"quirúrgicos","a��os":"años","limit��":"limitó","mǭximo":"máximo","Extensi��n":"Extensión","Invasi��n":"Invasión","linfǭtica":"linfática","Permeaci��n":"Permeación",
"mǸtodo":"método","TǸcnica":"Técnica","MǸtodo":"Método","Cǭlculo":"Cálculo",
}
for p in root.rglob('*.kt'):
    s=p.read_text(encoding='utf-8',errors='replace')
    n=s
    for k,v in repls.items():
        n=n.replace(k,v)
    # catch remaining U+FFFD common
    n=n.replace('\ufffd\ufffd','')
    if n!=s:
        p.write_text(n,encoding='utf-8',newline='\n')
        print('fixed',p)
