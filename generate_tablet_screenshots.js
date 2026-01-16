const { createCanvas, loadImage } = require('canvas');
const fs = require('fs');
const path = require('path');

const OUTPUT_DIR = __dirname;

// Play Store tablet screenshot size (landscape for 7-inch tablets)
const WIDTH = 2048;
const HEIGHT = 1536;

// Tablet frame dimensions
const TABLET_WIDTH = 900;
const TABLET_HEIGHT = 620;
const TABLET_X = (WIDTH - TABLET_WIDTH) / 2;
const TABLET_Y = 450;
const SCREEN_PADDING = 16;
const CORNER_RADIUS = 30;

async function createScreenshot(screenshotPath, title, subtitle, outputName, gradientColors) {
    const canvas = createCanvas(WIDTH, HEIGHT);
    const ctx = canvas.getContext('2d');

    // Background gradient
    const bgGradient = ctx.createLinearGradient(0, 0, WIDTH, HEIGHT);
    bgGradient.addColorStop(0, gradientColors[0]);
    bgGradient.addColorStop(0.5, gradientColors[1]);
    bgGradient.addColorStop(1, gradientColors[2]);
    ctx.fillStyle = bgGradient;
    ctx.fillRect(0, 0, WIDTH, HEIGHT);

    // Decorative elements - diagonal lines
    ctx.strokeStyle = 'rgba(200, 155, 60, 0.1)';
    ctx.lineWidth = 1;
    for (let i = -1000; i < 3500; i += 60) {
        ctx.beginPath();
        ctx.moveTo(i, 0);
        ctx.lineTo(i + HEIGHT, HEIGHT);
        ctx.stroke();
    }

    // Add subtle glow behind tablet
    const tabletGlow = ctx.createRadialGradient(WIDTH/2, TABLET_Y + TABLET_HEIGHT/2, 0, WIDTH/2, TABLET_Y + TABLET_HEIGHT/2, 500);
    tabletGlow.addColorStop(0, 'rgba(10, 200, 185, 0.2)');
    tabletGlow.addColorStop(1, 'rgba(10, 200, 185, 0)');
    ctx.fillStyle = tabletGlow;
    ctx.fillRect(0, 200, WIDTH, 1000);

    // Title
    ctx.fillStyle = '#F0E6D2';
    ctx.font = 'bold 90px Arial, sans-serif';
    ctx.textAlign = 'center';
    ctx.shadowColor = 'rgba(0, 0, 0, 0.5)';
    ctx.shadowBlur = 10;
    ctx.shadowOffsetY = 4;
    ctx.fillText(title, WIDTH / 2, 180);

    // Subtitle
    ctx.fillStyle = '#C89B3C';
    ctx.font = '48px Arial, sans-serif';
    ctx.fillText(subtitle, WIDTH / 2, 260);

    ctx.shadowColor = 'transparent';

    // Draw tablet frame
    drawTabletFrame(ctx, TABLET_X, TABLET_Y, TABLET_WIDTH, TABLET_HEIGHT);

    // Load and draw screenshot
    try {
        const screenshot = await loadImage(screenshotPath);

        // Calculate screen area inside tablet
        const screenX = TABLET_X + SCREEN_PADDING;
        const screenY = TABLET_Y + SCREEN_PADDING;
        const screenW = TABLET_WIDTH - SCREEN_PADDING * 2;
        const screenH = TABLET_HEIGHT - SCREEN_PADDING * 2;

        // Clip to rounded rectangle
        ctx.save();
        roundedRect(ctx, screenX, screenY, screenW, screenH, 15);
        ctx.clip();

        // Cover mode - fill entire screen, crop overflow
        const imgAspect = screenshot.width / screenshot.height;
        const screenAspect = screenW / screenH;

        let drawW, drawH, drawX, drawY;
        if (imgAspect < screenAspect) {
            // Image is taller - fit to width, crop height
            drawW = screenW;
            drawH = screenW / imgAspect;
            drawX = screenX;
            drawY = screenY + (screenH - drawH) / 2;
        } else {
            // Image is wider - fit to height, crop width
            drawH = screenH;
            drawW = screenH * imgAspect;
            drawX = screenX + (screenW - drawW) / 2;
            drawY = screenY;
        }

        ctx.drawImage(screenshot, drawX, drawY, drawW, drawH);
        ctx.restore();
    } catch (e) {
        console.log('Screenshot yuklenemedi: ' + screenshotPath);
    }

    // Bottom branding
    ctx.fillStyle = '#C89B3C';
    ctx.font = 'bold 36px Arial, sans-serif';
    ctx.textAlign = 'center';
    ctx.fillText("SUMMONER'S TOOLKIT", WIDTH / 2, 1380);

    ctx.fillStyle = '#A09B8C';
    ctx.font = '28px Arial, sans-serif';
    ctx.fillText("League of Legends Companion", WIDTH / 2, 1430);

    // Hextech crystal decorations
    drawHexagon(ctx, 150, 1400, 25, '#0AC8B9', 0.3);
    drawHexagon(ctx, WIDTH - 150, 1400, 25, '#0AC8B9', 0.3);

    // Save
    const buffer = canvas.toBuffer('image/png');
    const outputPath = path.join(OUTPUT_DIR, outputName);
    fs.writeFileSync(outputPath, buffer);
    console.log('✅ ' + outputName + ' olusturuldu');
}

function drawTabletFrame(ctx, x, y, w, h) {
    // Tablet shadow
    ctx.shadowColor = 'rgba(0, 0, 0, 0.5)';
    ctx.shadowBlur = 40;
    ctx.shadowOffsetY = 15;

    // Tablet body
    ctx.fillStyle = '#1a1a1a';
    roundedRect(ctx, x, y, w, h, CORNER_RADIUS);
    ctx.fill();

    ctx.shadowColor = 'transparent';

    // Tablet border (gold accent)
    ctx.strokeStyle = '#C89B3C';
    ctx.lineWidth = 3;
    roundedRect(ctx, x, y, w, h, CORNER_RADIUS);
    ctx.stroke();

    // Screen bezel
    ctx.fillStyle = '#0a0a0a';
    roundedRect(ctx, x + 10, y + 10, w - 20, h - 20, CORNER_RADIUS - 5);
    ctx.fill();

    // Front camera (top center for landscape)
    ctx.fillStyle = '#1a1a1a';
    ctx.beginPath();
    ctx.arc(x + w/2, y + 8, 4, 0, Math.PI * 2);
    ctx.fill();
}

function roundedRect(ctx, x, y, w, h, r) {
    ctx.beginPath();
    ctx.moveTo(x + r, y);
    ctx.lineTo(x + w - r, y);
    ctx.quadraticCurveTo(x + w, y, x + w, y + r);
    ctx.lineTo(x + w, y + h - r);
    ctx.quadraticCurveTo(x + w, y + h, x + w - r, y + h);
    ctx.lineTo(x + r, y + h);
    ctx.quadraticCurveTo(x, y + h, x, y + h - r);
    ctx.lineTo(x, y + r);
    ctx.quadraticCurveTo(x, y, x + r, y);
    ctx.closePath();
}

function drawHexagon(ctx, cx, cy, r, color, opacity) {
    ctx.fillStyle = color;
    ctx.globalAlpha = opacity;
    ctx.beginPath();
    for (let i = 0; i < 6; i++) {
        const angle = (Math.PI / 3) * i - Math.PI / 2;
        const px = cx + r * Math.cos(angle);
        const py = cy + r * Math.sin(angle);
        if (i === 0) ctx.moveTo(px, py);
        else ctx.lineTo(px, py);
    }
    ctx.closePath();
    ctx.fill();
    ctx.globalAlpha = 1;
}

async function main() {
    console.log('📱 Play Store tablet ekran goruntuleri olusturuluyor...\n');

    const screenshots = [
        {
            file: 'screenshot_1_home.png',
            title: 'Tüm Bilgiler',
            subtitle: 'Tek Uygulamada',
            output: 'tablet_ss_1.png',
            colors: ['#010A13', '#1E2328', '#010A13']
        },
        {
            file: 'screenshot_champions.png',
            title: '168+ Şampiyon',
            subtitle: 'Detaylı Bilgiler',
            output: 'tablet_ss_2.png',
            colors: ['#0a1015', '#1a252d', '#0a1015']
        },
        {
            file: 'screenshot_champion_detail.png',
            title: 'Şampiyon Detayları',
            subtitle: 'İstatistikler & Build',
            output: 'tablet_ss_3.png',
            colors: ['#10080a', '#251518', '#10080a']
        },
        {
            file: 'screenshot_counter.png',
            title: 'Yetenekler',
            subtitle: 'Tam Açıklamalar',
            output: 'tablet_ss_4.png',
            colors: ['#080a10', '#151a25', '#080a10']
        },
        {
            file: 'screenshot_ai.png',
            title: 'Lane Synergy',
            subtitle: 'En İyi Eşleşmeler',
            output: 'tablet_ss_5.png',
            colors: ['#0a100a', '#182518', '#0a100a']
        }
    ];

    for (const ss of screenshots) {
        const filePath = path.join(OUTPUT_DIR, ss.file);
        if (fs.existsSync(filePath)) {
            await createScreenshot(filePath, ss.title, ss.subtitle, ss.output, ss.colors);
        } else {
            console.log('⚠️ Dosya bulunamadi: ' + ss.file);
        }
    }

    console.log('\n✅ Tum tablet ekran goruntuleri hazir!');
    console.log('📁 Konum: ' + OUTPUT_DIR);
}

main().catch(console.error);
