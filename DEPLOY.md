# GitHub Deployment Guide for Number Trap

This guide shows you exactly how to deploy Number Trap on GitHub Pages so anyone can play it online.

---

## Table of Contents
1. [Option 1: GitHub Pages (Recommended)](#option-1-github-pages-recommended)
2. [Option 2: GitHub + GitHub Actions](#option-2-github--github-actions-advanced)
3. [Setting up Your Repository](#setting-up-your-repository)
4. [Troubleshooting](#troubleshooting)

---

## Option 1: GitHub Pages (Recommended)

This is the **easiest and fastest way** to deploy Number Trap online.

### Step 1: Create a GitHub Repository

1. Go to https://github.com/new
2. Fill in:
   - **Repository name**: `number-trap` (or any name)
   - **Description**: "A strategic number game - play online!"
   - **Public**: Select this (required for Pages)
   - **Add a README.md**: Optional
3. Click **Create Repository**

### Step 2: Clone the Repository Locally

```bash
cd your-projects-folder
git clone https://github.com/YOUR-USERNAME/number-trap.git
cd number-trap
```

### Step 3: Add the Game Files

Copy these files to your local repository:
- `index.html` (the web version)
- Optional: `README.md` for documentation

```
your-repository/
├── index.html
├── README.md
└── (other files)
```

### Step 4: Commit and Push to GitHub

```bash
git add index.html README.md
git commit -m "Add Number Trap web game"
git push origin main
```

### Step 5: Enable GitHub Pages

1. Go to your repository on GitHub
2. Click **Settings** → **Pages**
3. Under "Source":
   - Select **Deploy from a branch**
   - Branch: `main`
   - Folder: `/ (root)`
4. Click **Save**

### Step 6: Your Game is Live!

After a few seconds, you'll see:
```
Your site is published at: https://YOUR-USERNAME.github.io/number-trap/
```

**Share this URL with anyone to play!**

---

## Option 2: GitHub + GitHub Actions (Advanced)

This option adds automatic deployment features.

### Step 1-4: Same as Above

Follow Steps 1-4 from Option 1.

### Step 5: Create GitHub Actions Workflow

Create folder: `.github/workflows/`

Create file: `.github/workflows/deploy.yml`

```yaml
name: Deploy to GitHub Pages

on:
  push:
    branches:
      - main

jobs:
  build:
    runs-on: ubuntu-latest
    steps:
      - uses: actions/checkout@v3
      
      - name: Deploy to GitHub Pages
        uses: peaceiris/actions-gh-pages@v3
        with:
          github_token: ${{ secrets.GITHUB_TOKEN }}
          publish_dir: ./
```

### Step 6: Commit and Push

```bash
git add .
git commit -m "Add GitHub Actions deployment"
git push origin main
```

### Step 7: Enable Pages and Deploy

Same as Step 5 in Option 1, then GitHub Actions will automatically deploy when you push!

---

## Setting up Your Repository

### Recommended Repository Structure

```
number-trap/
├── index.html               # Web version
├── README.md                # Main documentation
├── DEPLOY.md                # This deployment guide
├── java/                    # Optional: Java version
│   ├── GameLogic.java
│   ├── GameWindow.java
│   ├── run.bat
│   └── run.sh
└── .github/
    └── workflows/
        └── deploy.yml       # (Optional) CI/CD
```

### README.md Template

Create a `README.md` in your repository root:

```markdown
# Number Trap

A strategic number game where you compete to avoid reaching 21!

## Play Online

👉 **[Play Here](https://YOUR-USERNAME.github.io/number-trap/)**

## How to Play

- Choose a game mode (AI or 2-Player)
- Take turns adding 1, 2, or 3 to the total
- Whoever reaches 21 loses!

## Game Features

- 🤖 Play against AI
- 👥 2-Player mode
- 📊 Score tracking
- 📱 Fully responsive (mobile friendly)

## Files

- `index.html` - Web game (playable online)
- `java/` - Desktop version (Java)

## Local Development

To test locally, just open `index.html` in your browser!

## Deployment

Deployed on GitHub Pages using the guide in `DEPLOY.md`
```

---

## Customization Tips

### Change Game Settings

Edit `index.html` and find this line:

```javascript
trapNumber: 21    // Change this number!
```

You can change 21 to any number you want.

### Customize Colors

In the `<style>` section, find:

```css
background: linear-gradient(135deg, #1e3a5f 0%, #2dd4bf 100%);
```

Change these color codes to customize the gradient!

### Add Your Name

In `index.html`, change:

```html
<h1>⚔ Number Trap ⚔</h1>
```

To:

```html
<h1>⚔ Number Trap by [Your Name] ⚔</h1>
```

---

## Troubleshooting

### Page not showing?

- Wait 2-5 minutes after enabling Pages
- Check Settings → Pages: "Your site is published at..."
- Verify `index.html` is in the root folder

### Game not loading?

- Make sure all files are uploaded
- Check file names are correct (case-sensitive)
- Clear browser cache (Ctrl+Shift+Delete)

### Want to unpublish?

Settings → Pages → Source: Change to "None"

### Custom domain?

Settings → Pages → Custom domain: Enter your domain

---

## Advanced Deployment Options

### Option A: Deploy with Netlify (Free)

1. Go to netlify.com
2. Click "New site from Git"
3. Connect your GitHub account
4. Select your number-trap repo
5. Netlify deploys automatically!

Benefits: Faster, more features, auto-updates

### Option B: Deploy with Vercel (Free)

1. Go to vercel.com
2. Click "New Project"
3. Import your GitHub repo
4. Deploy!

Benefits: Ultra-fast, edge locations worldwide

### Option C: Self-hosted (Advanced)

Deploy to your own server using FTP or SSH.

---

## Share Your Game

Once deployed, share these ways:

### Social Media
```
Play my Number Trap game online! 🎮
https://YOUR-USERNAME.github.io/number-trap/

Try to beat the AI at this strategic number game!
```

### QR Code
Generate a QR code from your URL using:
- https://qr-code-generator.com/
- Share on paper or digital flyers

### Discord/Slack
```
:game_controller: New game available!
Play Number Trap: https://YOUR-USERNAME.github.io/number-trap/
```

---

## Maintenance

### Update the game:

```bash
# Make changes to index.html
git add index.html
git commit -m "Update game features"
git push origin main
```

Changes deploy automatically!

### View analytics:

GitHub doesn't provide traffic stats for Pages. Use:
- Google Analytics
- Statcounter
- Your analytics tool

---

## Success! 🎉

Your game is now live and playable online!

### What's Next?

- ✅ Share with friends
- ✅ Add to your portfolio
- ✅ Submit to game sites
- ✅ Customize and enhance
- ✅ Add multiplayer features

---

## Support

Having issues? 

1. Check this guide again
2. Review GitHub Pages documentation: https://pages.github.com/
3. Common issues: File names, branch names, folder structure

---

**Good luck! Your game is ready for the world!** 🌍🎮
