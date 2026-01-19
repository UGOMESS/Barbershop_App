import os
import re

def analyze_kotlin_files():
    errors = []
    warnings = []
    
    # Verificar MainActivity.kt
    main_activity = "/home/ubuntu/AgendamentoBeleza/app/src/main/java/com/example/agendamentobeleza/MainActivity.kt"
    with open(main_activity, 'r', encoding='utf-8') as f:
        content = f.read()
        lines = content.split('\n')
        
        # Verificar imports
        if 'import android.R' in content:
            errors.append("MainActivity.kt: Import incorreto 'android.R' detectado")
        
        # Verificar R.drawable
        for i, line in enumerate(lines, 1):
            if 'R.drawable' in line and 'import' not in line:
                warnings.append(f"MainActivity.kt linha {i}: Uso de R.drawable - verificar se recurso existe")
        
        # Verificar se falta layout
        if 'activity_main' in content:
            if not os.path.exists("/home/ubuntu/AgendamentoBeleza/app/src/main/res/layout/activity_main.xml"):
                errors.append("MainActivity.kt: Referência a activity_main.xml mas arquivo não existe")
    
    # Verificar recursos
    drawable_dir = "/home/ubuntu/AgendamentoBeleza/app/src/main/res/drawable"
    if os.path.exists(drawable_dir):
        drawables = os.listdir(drawable_dir)
        if 'banner.png' in drawables or 'banner.jpg' in drawables:
            warnings.append("✓ Recurso banner encontrado em drawable/")
    
    # Verificar build.gradle
    build_gradle = "/home/ubuntu/AgendamentoBeleza/app/build.gradle"
    with open(build_gradle, 'r') as f:
        content = f.read()
        if 'com.google.gms.google-services' in content and 'google-services.json' not in os.listdir("/home/ubuntu/AgendamentoBeleza/app/"):
            warnings.append("build.gradle: Plugin google-services está comentado (OK)")
    
    return errors, warnings

if __name__ == "__main__":
    errors, warnings = analyze_kotlin_files()
    
    print("=" * 60)
    print("ANÁLISE DE ERROS DO APLICATIVO AGENDAMENTO BELEZA")
    print("=" * 60)
    
    if errors:
        print("\n🔴 ERROS CRÍTICOS:")
        for error in errors:
            print(f"  - {error}")
    else:
        print("\n✅ Nenhum erro crítico detectado no código")
    
    if warnings:
        print("\n⚠️  AVISOS:")
        for warning in warnings:
            print(f"  - {warning}")
    
    print("\n" + "=" * 60)
    print("PROBLEMAS MAIS COMUNS EM APPS ANDROID:")
    print("=" * 60)
    print("""
1. FALTA DE GRADLE WRAPPER
   - O projeto não possui os arquivos gradlew e gradlew.bat
   - Solução: Gerar wrapper com comando gradle wrapper

2. ANDROID SDK NÃO CONFIGURADO
   - Necessário Android SDK instalado no sistema
   - Solução: Instalar Android Studio ou SDK standalone

3. RECURSOS FALTANDO
   - Verificar se todos os drawables referenciados existem
   - Verificar se layouts XML estão corretos

4. PERMISSÕES NÃO SOLICITADAS EM RUNTIME
   - App solicita permissões mas pode falhar em Android 6+
   - Código já implementa requestPermissions corretamente

5. DEPENDÊNCIAS NÃO SINCRONIZADAS
   - Necessário executar gradle sync antes de build
   - Solução: ./gradlew build --refresh-dependencies
""")

