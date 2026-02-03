# 📊 UML Diagrams - Video Streaming API

This folder contains comprehensive UML diagrams for the Video Streaming API project.

## 📁 Available Diagrams

| Diagram | File | Purpose |
|---------|------|---------|
| **Sequence Diagram** | `user-registration-sequence.puml` | Shows the complete flow of user registration including validation, error handling, and database operations |
| **Payment Sequence** | `payment-sequence.puml` | Shows the payment creation flow with credit card validation |
| **Class Diagram** | `class-diagram.puml` | Complete class structure showing all layers, relationships, and dependencies |
| **Component Diagram** | `component-diagram.puml` | High-level system architecture showing components and their interactions |
| **Activity Diagram** | `activity-diagram.puml` | Business logic flow for user registration with decision points |
| **Database Schema** | `database-schema.puml` | Entity-Relationship Diagram (ERD) showing database tables, constraints, and relationships |
| **Deployment Diagram** | `deployment-diagram.puml` | System deployment architecture showing runtime components |

---

## 🎨 How to View/Render These Diagrams

### **Option 1: Online PlantUML Editor (Easiest - No Installation)**

1. Go to **[PlantUML Online Editor](http://www.plantuml.com/plantuml/uml/)**
2. Copy the content of any `.puml` file
3. Paste it into the editor
4. The diagram will render automatically
5. **Download options:**
   - Click **PNG** to download as image
   - Click **SVG** to download as vector graphic
   - Click **PDF** to download as PDF

### **Option 2: VS Code Extension (Recommended for Development)**

1. Install **PlantUML extension** in VS Code:
   - Open VS Code
   - Go to Extensions (Ctrl+Shift+X / Cmd+Shift+X)
   - Search for "PlantUML"
   - Install the extension by jebbs

2. **View diagrams:**
   - Open any `.puml` file
   - Press `Alt+D` (Windows/Linux) or `Option+D` (Mac)
   - Or right-click → "Preview Current Diagram"

3. **Export diagrams:**
   - Right-click on the diagram preview
   - Select "Export Current Diagram"
   - Choose format: PNG, SVG, PDF, etc.

### **Option 3: IntelliJ IDEA Plugin**

1. Install **PlantUML Integration** plugin:
   - Go to Settings → Plugins
   - Search for "PlantUML integration"
   - Install and restart

2. **View diagrams:**
   - Open any `.puml` file
   - The preview appears automatically on the right side

3. **Export:**
   - Right-click on preview → "Save Diagram"

### **Option 4: Command Line (For Batch Processing)**

1. **Install PlantUML:**
   ```bash
   # macOS
   brew install plantuml
   
   # Ubuntu/Debian
   sudo apt-get install plantuml
   
   # Windows (with Chocolatey)
   choco install plantuml
   ```

2. **Generate all diagrams as PNG:**
   ```bash
   cd diagrams
   plantuml *.puml
   ```

3. **Generate as SVG (better quality):**
   ```bash
   plantuml -tsvg *.puml
   ```

4. **Generate as PDF:**
   ```bash
   plantuml -tpdf *.puml
   ```

### **Option 5: Markdown Preview (GitHub/GitLab)**

GitHub and GitLab don't natively render PlantUML, but you can use:

**PlantUML Proxy URL:**
```markdown
![Diagram](http://www.plantuml.com/plantuml/proxy?src=https://raw.githubusercontent.com/YOUR_USERNAME/YOUR_REPO/main/diagrams/class-diagram.puml)
```

---

## 📥 Quick Export Guide

### **For Demo Presentation:**

1. **Open** `http://www.plantuml.com/plantuml/uml/`
2. **Copy-paste** each `.puml` file content
3. **Download as PNG** (for PowerPoint/Google Slides)
4. **Download as SVG** (for high-quality scaling)

### **Recommended Export Settings:**

| Use Case | Format | Why |
|----------|--------|-----|
| **PowerPoint/Keynote** | PNG (300 DPI) | Best compatibility |
| **Documentation** | SVG | Scalable, crisp at any size |
| **Printing** | PDF | Professional quality |
| **Web/HTML** | SVG or PNG | Fast loading |

---

## 🎯 Diagram Usage in Demo

### **1. User Registration Sequence Diagram**
**When to use:** Explaining the complete user registration flow
- Shows validation steps
- Shows error handling (age check, duplicate username)
- Shows password hashing
- Shows credit card masking

### **2. Payment Sequence Diagram**
**When to use:** Explaining payment processing
- Shows credit card lookup
- Shows error handling (card not found)
- Shows amount validation

### **3. Class Diagram**
**When to use:** Explaining code architecture
- Shows all classes and their relationships
- Shows layered architecture
- Shows dependency injection

### **4. Component Diagram**
**When to use:** High-level system overview
- Shows system components
- Shows technology stack
- Shows data flow

### **5. Activity Diagram**
**When to use:** Explaining business logic
- Shows decision points
- Shows validation flow
- Shows error paths

### **6. Database Schema**
**When to use:** Explaining data model
- Shows tables and relationships
- Shows constraints
- Shows indexes

### **7. Deployment Diagram**
**When to use:** Explaining runtime architecture
- Shows deployment structure
- Shows configuration
- Shows build process

---

## 🖼️ Sample Demo Flow

### **Slide 1: System Overview**
- Use **Component Diagram**
- Explain: "This is the high-level architecture"

### **Slide 2: Database Design**
- Use **Database Schema Diagram**
- Explain: "Here's our data model with constraints"

### **Slide 3: Code Architecture**
- Use **Class Diagram**
- Explain: "This shows our layered architecture"

### **Slide 4: User Registration Flow**
- Use **User Registration Sequence Diagram**
- Explain: "Let's walk through a user registration"

### **Slide 5: Payment Flow**
- Use **Payment Sequence Diagram**
- Explain: "Here's how payments are processed"

### **Slide 6: Business Logic**
- Use **Activity Diagram**
- Explain: "This shows our validation and error handling"

### **Slide 7: Deployment**
- Use **Deployment Diagram**
- Explain: "This is how the application is deployed"

---

## 🎨 Customization

To modify diagrams:

1. **Edit the `.puml` file** with any text editor
2. **Change colors:**
   ```plantuml
   skinparam backgroundColor #FFFFFF
   skinparam classBackgroundColor LightBlue
   ```
3. **Add notes:**
   ```plantuml
   note right of ClassName
     Your note here
   end note
   ```
4. **Change theme:**
   ```plantuml
   !theme plain
   ' or
   !theme bluegray
   ```

---

## 📚 Resources

- **PlantUML Official:** https://plantuml.com/
- **PlantUML Cheat Sheet:** https://plantuml.com/guide
- **Online Editor:** http://www.plantuml.com/plantuml/uml/
- **VS Code Extension:** https://marketplace.visualstudio.com/items?itemName=jebbs.plantuml

---

## ✅ Checklist for Demo

- [ ] Export all diagrams as PNG (300 DPI)
- [ ] Export all diagrams as SVG (for backup)
- [ ] Test diagrams in presentation software
- [ ] Prepare talking points for each diagram
- [ ] Print database schema as handout (optional)
- [ ] Have PlantUML online editor open (for live editing if needed)

---

**Good luck with your demo!** 🚀

