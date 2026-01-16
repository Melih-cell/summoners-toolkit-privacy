const { createCanvas, loadImage } = require('canvas');
const fs = require('fs');
const path = require('path');

const OUTPUT_DIR = __dirname;

// Play Store screenshot size (portrait)
const WIDTH = 1080;
const HEIGHT = 1920;

// Phone frame dimensions
const PHONE_WIDTH = 380;
const PHONE_HEIGHT = 780;
const PHONE_X = (WIDTH - PHONE_WIDTH) / 2;
const PHONE_Y = 400;
const SCREEN_PADDING = 12;
const CORNER_RADIUS = 35;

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

    // Decorative elements
    ctx.strokeStyle = 'rgba(200, 155, 60, 0.1)';
    ctx.lineWidth = 1;
    for (let i = -500; i < 2500; i += 60) {
        ctx.beginPath();
        ctx.moveTo(i, 0);
        ctx.lineTo(i + HEIGHT, HEIGHT);
        ctx.stroke();
    }

    // Add subtle glow behind phone
    const phoneGlow = ctx.createRadialGradient(WIDTH/2, PHONE_Y + PHONE_HEIGHT/2, 0, WIDTH/2, PHONE_Y + PHONE_HEIGHT/2, 400);
    phoneGlow.addColorStop(0, 'rgba(10, 200, 185, 0.2)');
    phoneGlow.addColorStop(1, 'rgba(10, 200, 185, 0)');
    ctx.fillStyle = phoneGlow;
    ctx.fillRect(0, 200, WIDTH, 1200);

    // Title
    ctx.fillStyle = '#F0E6D2';
    ctx.font = 'bold 72px Arial, sans-serif';
    ctx.textAlign = 'center';
    ctx.shadowColor = 'rgba(0, 0, 0, 0.5)';
    ctx.shadowBlur = 10;
    ctx.shadowOffsetY = 4;
    ctx.fillText(title, WIDTH / 2, 150);

    // Subtitle
    ctx.fillStyle = '#C89B3C';
    ctx.font = '36px Arial, sans-serif';
    ctx.fillText(subtitle, WIDTH / 2, 220);

    ctx.shadowColor = 'transparent';

    // Draw phone frame
    drawPhoneFrame(ctx, PHONE_X, PHONE_Y, PHONE_WIDTH, PHONE_HEIGHT);

    // Load and draw screenshot
    try {
        const screenshot = await loadImage(screenshotPath);

        // Calculate screen area inside phone
        const screenX = PHONE_X + SCREEN_PADDING;
        const screenY = PHONE_Y + SCREEN_PADDING + 25; // Extra for notch area
        const screenW = PHONE_WIDTH - SCREEN_PADDING * 2;
        const screenH = PHONE_HEIGHT - SCREEN_PADDING * 2 - 50;

        // Clip to rounded rectangle
        ctx.save();
        roundedRect(ctx, screenX, screenY, screenW, screenH, 20);
        ctx.clip();
        ctx.drawImage(screenshot, screenX, screenY, screenW, screenH);
        ctx.restore();
    } catch (e) {
        console.log('Screenshot yüklenemedi: ' + screenshotPath);
    }

    // Bottom branding
    ctx.fillStyle = '#C89B3C';
    ctx.font = 'bold 28px Arial, sans-serif';
    ctx.textAlign = 'center';
    ctx.fillText("SUMMONER'S TOOLKIT", WIDTH / 2, 1750);

    ctx.fillStyle = '#A09B8C';
    ctx.font = '22px Arial, sans-serif';
    ctx.fillText("League of Legends Companion", WIDTH / 2, 1790);

    // Hextech crystal decorations
    drawHexagon(ctx, 100, 1770, 20, '#0AC8B9', 0.3);
    drawHexagon(ctx, WIDTH - 100, 1770, 20, '#0AC8B9', 0.3);

    // Save
    const buffer = canvas.toBuffer('image/png');
    const outputPath = path.join(OUTPUT_DIR, outputName);
    fs.writeFileSync(outputPath, buffer);
    console.log('✅ ' + outputName + ' oluşturuldu');
}

function drawPhoneFrame(ctx, x, y, w, h) {
    // Phone shadow
    ctx.shadowColor = 'rgba(0, 0, 0, 0.5)';
    ctx.shadowBlur = 30;
    ctx.shadowOffsetY = 10;

    // Phone body
    ctx.fillStyle = '#1a1a1a';
    roundedRect(ctx, x, y, w, h, CORNER_RADIUS);
    ctx.fill();

    ctx.shadowColor = 'transparent';

    // Phone border (gold accent)
    ctx.strokeStyle = '#C89B3C';
    ctx.lineWidth = 2;
    roundedRect(ctx, x, y, w, h, CORNER_RADIUS);
    ctx.stroke();

    // Screen bezel
    ctx.fillStyle = '#0a0a0a';
    roundedRect(ctx, x + 8, y + 8, w - 16, h - 16, CORNER_RADIUS - 5);
    ctx.fill();

    // Notch/camera area
    ctx.fillStyle = '#1a1a1a';
    ctx.beginPath();
    ctx.arc(x + w/2, y + 20, 8, 0, Math.PI * 2);
    ctx.fill();

    // Home indicator
    ctx.fillStyle = '#333';
    roundedRect(ctx, x + w/2 - 50, y + h - 20, 100, 5, 3);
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
    console.log('📱 Play Store ekran görüntüleri oluşturuluyor...\n');

    const screenshots = [
        {
            file: 'screenshot_1_home.png',
            title: 'Tüm Bilgiler',
            subtitle: 'Tek Uygulamada',
            output: 'playstore_ss_1.png',
            colors: ['#010A13', '#1E2328', '#010A13']
        },
        {
            file: 'screenshot_champions.png',
            title: '168+ Şampiyon',
            subtitle: 'Detaylı Bilgiler',
            output: 'playstore_ss_2.png',
            colors: ['#0a1015', '#1a252d', '#0a1015']
        },
        {
            file: 'screenshot_champion_detail.png',
            title: 'Şampiyon Detayları',
            subtitle: 'İstatistikler & Build',
            output: 'playstore_ss_3.png',
            colors: ['#10080a', '#251518', '#10080a']
        },
        {
            file: 'screenshot_counter.png',
            title: 'Yetenekler',
            subtitle: 'Tam Açıklamalar',
            output: 'playstore_ss_4.png',
            colors: ['#080a10', '#151a25', '#080a10']
        },
        {
            file: 'screenshot_ai.png',
            title: 'Lane Synergy',
            subtitle: 'En İyi Eşleşmeler',
            output: 'playstore_ss_5.png',
            colors: ['#0a100a', '#182518', '#0a100a']
        }
    ];

    for (const ss of screenshots) {
        const filePath = path.join(OUTPUT_DIR, ss.file);
        if (fs.existsSync(filePath)) {
            await createScreenshot(filePath, ss.title, ss.subtitle, ss.output, ss.colors);
        } else {
            console.log('⚠️ Dosya bulunamadı: ' + ss.file);
        }
    }

    console.log('\n✅ Tüm Play Store ekran görüntüleri hazır!');
    console.log('📁 Konum: ' + OUTPUT_DIR);
}

main().catch(console.error);
