#!/bin/bash

# Export all PlantUML diagrams to PNG and SVG formats
# Usage: ./export-diagrams.sh

echo "🎨 Exporting PlantUML diagrams..."
echo ""

# Check if plantuml is installed
if ! command -v plantuml &> /dev/null
then
    echo "❌ PlantUML is not installed!"
    echo ""
    echo "📦 Install PlantUML:"
    echo "  macOS:    brew install plantuml"
    echo "  Ubuntu:   sudo apt-get install plantuml"
    echo "  Windows:  choco install plantuml"
    echo ""
    echo "Or use the online editor: http://www.plantuml.com/plantuml/uml/"
    exit 1
fi

# Create output directories
mkdir -p output/png
mkdir -p output/svg
mkdir -p output/pdf

echo "📁 Created output directories"
echo ""

# Export to PNG (high quality)
echo "🖼️  Generating PNG files..."
plantuml -tpng -o output/png *.puml
echo "✅ PNG files generated in output/png/"
echo ""

# Export to SVG (scalable)
echo "🎨 Generating SVG files..."
plantuml -tsvg -o output/svg *.puml
echo "✅ SVG files generated in output/svg/"
echo ""

# Export to PDF (printable)
echo "📄 Generating PDF files..."
plantuml -tpdf -o output/pdf *.puml
echo "✅ PDF files generated in output/pdf/"
echo ""

echo "🎉 All diagrams exported successfully!"
echo ""
echo "📊 Generated files:"
ls -lh output/png/*.png 2>/dev/null | awk '{print "  PNG: " $9 " (" $5 ")"}'
ls -lh output/svg/*.svg 2>/dev/null | awk '{print "  SVG: " $9 " (" $5 ")"}'
ls -lh output/pdf/*.pdf 2>/dev/null | awk '{print "  PDF: " $9 " (" $5 ")"}'
echo ""
echo "🚀 Ready for your demo!"

