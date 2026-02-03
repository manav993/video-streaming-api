@echo off
REM Export all PlantUML diagrams to PNG and SVG formats
REM Usage: export-diagrams.bat

echo 🎨 Exporting PlantUML diagrams...
echo.

REM Check if plantuml is installed
where plantuml >nul 2>nul
if %ERRORLEVEL% NEQ 0 (
    echo ❌ PlantUML is not installed!
    echo.
    echo 📦 Install PlantUML:
    echo   Windows: choco install plantuml
    echo   Or download from: https://plantuml.com/download
    echo.
    echo Or use the online editor: http://www.plantuml.com/plantuml/uml/
    exit /b 1
)

REM Create output directories
if not exist "output\png" mkdir output\png
if not exist "output\svg" mkdir output\svg
if not exist "output\pdf" mkdir output\pdf

echo 📁 Created output directories
echo.

REM Export to PNG (high quality)
echo 🖼️  Generating PNG files...
plantuml -tpng -o output/png *.puml
echo ✅ PNG files generated in output\png\
echo.

REM Export to SVG (scalable)
echo 🎨 Generating SVG files...
plantuml -tsvg -o output/svg *.puml
echo ✅ SVG files generated in output\svg\
echo.

REM Export to PDF (printable)
echo 📄 Generating PDF files...
plantuml -tpdf -o output/pdf *.puml
echo ✅ PDF files generated in output\pdf\
echo.

echo 🎉 All diagrams exported successfully!
echo.
echo 📊 Check the output folder for generated files
echo.
echo 🚀 Ready for your demo!
pause

