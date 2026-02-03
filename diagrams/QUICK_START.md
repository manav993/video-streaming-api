# 🚀 Quick Start - UML Diagrams for Demo

## ⚡ Fastest Way to View Diagrams (No Installation)

### **Option 1: Open HTML File (Recommended)**

1. **Open** `view-diagrams.html` in your browser
2. **Click** on any diagram to view full size
3. **Download** diagrams directly from the page

```bash
# macOS/Linux
open diagrams/view-diagrams.html

# Windows
start diagrams/view-diagrams.html
```

---

### **Option 2: Online PlantUML Editor**

1. Go to **http://www.plantuml.com/plantuml/uml/**
2. Copy content from any `.puml` file
3. Paste into the editor
4. Click **PNG** or **SVG** to download

---

## 📥 Download All Diagrams at Once

### **If you have PlantUML installed:**

```bash
# macOS/Linux
cd diagrams
./export-diagrams.sh

# Windows
cd diagrams
export-diagrams.bat
```

This creates:
- `output/png/` - PNG images (for PowerPoint)
- `output/svg/` - SVG images (scalable)
- `output/pdf/` - PDF files (printable)

---

### **If you DON'T have PlantUML:**

**Install it quickly:**

```bash
# macOS
brew install plantuml

# Ubuntu/Debian
sudo apt-get install plantuml

# Windows (with Chocolatey)
choco install plantuml
```

---

## 📊 Available Diagrams

| # | Diagram | File | Best For |
|---|---------|------|----------|
| 1 | **User Registration Flow** | `user-registration-sequence.puml` | Explaining registration process |
| 2 | **Payment Flow** | `payment-sequence.puml` | Explaining payment processing |
| 3 | **Class Diagram** | `class-diagram.puml` | Showing code architecture |
| 4 | **Component Architecture** | `component-diagram.puml` | System overview |
| 5 | **Business Logic** | `activity-diagram.puml` | Explaining validation flow |
| 6 | **Database Schema** | `database-schema.puml` | Showing data model |
| 7 | **Deployment** | `deployment-diagram.puml` | Runtime architecture |

---

## 🎯 For Your Demo

### **Recommended Order:**

1. **Start with:** Component Diagram (system overview)
2. **Then show:** Database Schema (data model)
3. **Deep dive:** User Registration Sequence (detailed flow)
4. **Explain code:** Class Diagram (architecture)
5. **Show logic:** Activity Diagram (business rules)

---

## 💡 Pro Tips

### **For PowerPoint/Keynote:**
- Use **PNG** format (best compatibility)
- Export at 300 DPI for crisp quality

### **For Documentation:**
- Use **SVG** format (scales perfectly)
- Embed in Markdown or HTML

### **For Printing:**
- Use **PDF** format (professional quality)
- Print Database Schema as handout

---

## 🔧 Troubleshooting

### **Diagrams not rendering?**
- Make sure you have Java installed: `java -version`
- PlantUML requires Java 8 or higher

### **Export script not working?**
- Make script executable: `chmod +x export-diagrams.sh`
- Or use online editor instead

### **Need to edit diagrams?**
- Edit `.puml` files with any text editor
- See `README.md` for PlantUML syntax guide

---

## 📞 Quick Links

- **Online Editor:** http://www.plantuml.com/plantuml/uml/
- **PlantUML Docs:** https://plantuml.com/
- **Download PlantUML:** https://plantuml.com/download

---

## ✅ Pre-Demo Checklist

- [ ] Open `view-diagrams.html` to verify all diagrams
- [ ] Export diagrams to PNG for presentation
- [ ] Test diagrams in PowerPoint/Keynote
- [ ] Prepare talking points for each diagram
- [ ] Have online editor open as backup

---

**You're ready for your demo!** 🎉

**Questions?** Check `README.md` for detailed instructions.

