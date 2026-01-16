const { createCanvas } = require('canvas');
const fs = require('fs');
const path = require('path');

const canvas = createCanvas(1024, 500);
const ctx = canvas.getContext('2d');

function drawFeatureGraphic() {
    // Background gradient
    const bgGradient = ctx.createLinearGradient(0, 0, 1024, 500);
    bgGradient.addColorStop(0, '#010A13');
    bgGradient.addColorStop(0.5, '#1E2328');
    bgGradient.addColorStop(1, '#010A13');
    ctx.fillStyle = bgGradient;
    ctx.fillRect(0, 0, 1024, 500);

    // Decorative diagonal lines
    ctx.strokeStyle = 'rgba(200, 155, 60, 0.1)';
    ctx.lineWidth = 1;
    for (let i = -500; i < 1500; i += 40) {
        ctx.beginPath();
        ctx.moveTo(i, 0);
        ctx.lineTo(i + 500, 500);
        ctx.stroke();
    }

    // Gold glow on left side (behind icon)
    const leftGlow = ctx.createRadialGradient(200, 250, 0, 200, 250, 200);
    leftGlow.addColorStop(0, 'rgba(200, 155, 60, 0.15)');
    leftGlow.addColorStop(0.5, 'rgba(200, 155, 60, 0.05)');
    leftGlow.addColorStop(1, 'rgba(200, 155, 60, 0)');
    ctx.fillStyle = leftGlow;
    ctx.fillRect(0, 0, 400, 500);

    // Cyan glow on right
    const rightGlow = ctx.createRadialGradient(850, 250, 0, 850, 250, 250);
    rightGlow.addColorStop(0, 'rgba(10, 200, 185, 0.1)');
    rightGlow.addColorStop(1, 'rgba(10, 200, 185, 0)');
    ctx.fillStyle = rightGlow;
    ctx.fillRect(600, 0, 424, 500);

    // Draw mini icon on left side
    drawMiniIcon(180, 250, 0.35);

    // Title: "Summoner's"
    ctx.fillStyle = '#F0E6D2';
    ctx.font = '300 62px Arial, sans-serif';
    ctx.textAlign = 'left';
    ctx.fillText("Summoner's", 400, 200);

    // Title: "Toolkit"
    ctx.fillStyle = '#C89B3C';
    ctx.font = 'bold 72px Arial, sans-serif';
    ctx.fillText("Toolkit", 400, 280);

    // Subtitle
    ctx.fillStyle = '#A09B8C';
    ctx.font = '28px Arial, sans-serif';
    ctx.fillText("League of Legends Companion", 400, 340);

    // Feature highlights with icons
    drawFeatureItem(420, 390, "Champions & Builds");
    drawFeatureItem(650, 390, "Counter Picks");
    drawFeatureItem(850, 390, "AI Assistant");

    // Decorative line under title
    const lineGradient = ctx.createLinearGradient(400, 0, 750, 0);
    lineGradient.addColorStop(0, '#C89B3C');
    lineGradient.addColorStop(0.5, '#0AC8B9');
    lineGradient.addColorStop(1, 'rgba(10, 200, 185, 0)');
    ctx.strokeStyle = lineGradient;
    ctx.lineWidth = 2;
    ctx.beginPath();
    ctx.moveTo(400, 300);
    ctx.lineTo(750, 300);
    ctx.stroke();

    // Corner decorations
    drawCornerDecoration(20, 20, 1);
    drawCornerDecoration(1004, 20, -1);
    drawCornerDecoration(20, 480, 1);
    drawCornerDecoration(1004, 480, -1);
}

function drawMiniIcon(cx, cy, scale) {
    ctx.save();
    ctx.translate(cx, cy);
    ctx.scale(scale, scale);
    ctx.translate(-256, -270);

    // Outer rune circle
    ctx.strokeStyle = 'rgba(200, 155, 60, 0.5)';
    ctx.lineWidth = 4;
    ctx.beginPath();
    ctx.arc(256, 270, 145, 0, Math.PI * 2);
    ctx.stroke();

    // Inner ring
    ctx.strokeStyle = 'rgba(200, 155, 60, 0.25)';
    ctx.lineWidth = 2;
    ctx.beginPath();
    ctx.arc(256, 270, 115, 0, Math.PI * 2);
    ctx.stroke();

    // Rune marks
    ctx.fillStyle = '#C89B3C';
    drawDiamond(256, 127, 10, 15);
    drawDiamond(256, 413, 10, 15);
    drawDiamond(113, 270, 15, 10);
    drawDiamond(399, 270, 15, 10);

    // Draw swords
    drawSword(-45, cx, cy, scale);
    drawSword(45, cx, cy, scale);

    // Hextech Crystal
    drawCrystal();

    ctx.restore();
}

function drawDiamond(x, y, w, h) {
    ctx.beginPath();
    ctx.moveTo(x, y - h/2);
    ctx.lineTo(x + w/2, y);
    ctx.lineTo(x, y + h/2);
    ctx.lineTo(x - w/2, y);
    ctx.closePath();
    ctx.fill();
}

function drawSword(angle) {
    ctx.save();
    ctx.translate(256, 285);
    ctx.rotate(angle * Math.PI / 180);
    ctx.translate(-256, -285);

    // Blade
    const bladeGradient = ctx.createLinearGradient(242, 0, 270, 0);
    if (angle < 0) {
        bladeGradient.addColorStop(0, '#D4AF37');
        bladeGradient.addColorStop(0.5, '#F0E6D2');
        bladeGradient.addColorStop(1, '#C89B3C');
    } else {
        bladeGradient.addColorStop(0, '#C89B3C');
        bladeGradient.addColorStop(0.5, '#F0E6D2');
        bladeGradient.addColorStop(1, '#D4AF37');
    }
    ctx.fillStyle = bladeGradient;
    ctx.beginPath();
    ctx.moveTo(256, 155);
    ctx.lineTo(270, 175);
    ctx.lineTo(270, 290);
    ctx.lineTo(256, 310);
    ctx.lineTo(242, 290);
    ctx.lineTo(242, 175);
    ctx.closePath();
    ctx.fill();

    // Blade highlight
    ctx.fillStyle = 'rgba(255, 255, 255, 0.3)';
    ctx.beginPath();
    ctx.moveTo(256, 160);
    ctx.lineTo(262, 175);
    ctx.lineTo(262, 285);
    ctx.lineTo(256, 300);
    ctx.closePath();
    ctx.fill();

    // Guard
    ctx.fillStyle = '#C89B3C';
    ctx.beginPath();
    ctx.moveTo(226, 290);
    ctx.lineTo(286, 290);
    ctx.lineTo(280, 308);
    ctx.lineTo(232, 308);
    ctx.closePath();
    ctx.fill();

    ctx.fillStyle = '#D4AF37';
    ctx.beginPath();
    ctx.moveTo(230, 292);
    ctx.lineTo(282, 292);
    ctx.lineTo(278, 304);
    ctx.lineTo(234, 304);
    ctx.closePath();
    ctx.fill();

    // Handle
    ctx.fillStyle = '#785A28';
    ctx.fillRect(244, 308, 24, 55);

    ctx.fillStyle = '#5C4420';
    ctx.fillRect(248, 310, 4, 50);

    ctx.fillStyle = '#8B6914';
    ctx.fillRect(260, 310, 4, 50);

    // Handle wraps
    ctx.fillStyle = 'rgba(200, 155, 60, 0.5)';
    ctx.fillRect(244, 318, 24, 3);
    ctx.fillRect(244, 330, 24, 3);
    ctx.fillRect(244, 342, 24, 3);

    // Pommel
    ctx.fillStyle = '#C89B3C';
    ctx.beginPath();
    ctx.arc(256, 373, 14, 0, Math.PI * 2);
    ctx.fill();

    ctx.fillStyle = '#D4AF37';
    ctx.beginPath();
    ctx.arc(256, 373, 8, 0, Math.PI * 2);
    ctx.fill();

    ctx.restore();
}

function drawCrystal() {
    // Crystal glow
    const glowGradient = ctx.createRadialGradient(256, 270, 0, 256, 270, 60);
    glowGradient.addColorStop(0, 'rgba(10, 200, 185, 0.6)');
    glowGradient.addColorStop(1, 'rgba(10, 200, 185, 0)');
    ctx.fillStyle = glowGradient;
    drawHexagon(256, 270, 50);
    ctx.fill();

    // Crystal outer frame
    ctx.strokeStyle = '#C89B3C';
    ctx.lineWidth = 4;
    drawHexagon(256, 270, 50);
    ctx.stroke();

    // Crystal inner
    const crystalGradient = ctx.createRadialGradient(256, 270, 0, 256, 270, 42);
    crystalGradient.addColorStop(0, '#FFFFFF');
    crystalGradient.addColorStop(0.2, '#0AC8B9');
    crystalGradient.addColorStop(0.6, '#0397AB');
    crystalGradient.addColorStop(1, '#005A82');
    ctx.fillStyle = crystalGradient;
    drawHexagon(256, 270, 42);
    ctx.fill();

    // Crystal highlight
    const highlightGradient = ctx.createLinearGradient(230, 240, 280, 300);
    highlightGradient.addColorStop(0, 'rgba(255, 255, 255, 0.7)');
    highlightGradient.addColorStop(0.5, 'rgba(10, 200, 185, 0.3)');
    highlightGradient.addColorStop(1, 'rgba(0, 0, 0, 0)');
    ctx.fillStyle = highlightGradient;
    drawHexagon(256, 270, 28);
    ctx.fill();

    // Center spark
    ctx.fillStyle = '#FFFFFF';
    drawDiamond(256, 270, 16, 20);
    ctx.beginPath();
    ctx.arc(256, 270, 4, 0, Math.PI * 2);
    ctx.fill();

    // Sparkles
    ctx.fillStyle = 'rgba(10, 200, 185, 0.7)';
    drawDiamond(312, 270, 12, 8);
    drawDiamond(200, 270, 12, 8);
    drawDiamond(256, 212, 10, 12);
    drawDiamond(256, 328, 10, 12);
}

function drawHexagon(cx, cy, r) {
    ctx.beginPath();
    for (let i = 0; i < 6; i++) {
        const angle = (Math.PI / 3) * i - Math.PI / 2;
        const x = cx + r * Math.cos(angle);
        const y = cy + r * Math.sin(angle);
        if (i === 0) ctx.moveTo(x, y);
        else ctx.lineTo(x, y);
    }
    ctx.closePath();
}

function drawFeatureItem(x, y, text) {
    // Small hexagon icon
    ctx.fillStyle = '#0AC8B9';
    ctx.beginPath();
    for (let i = 0; i < 6; i++) {
        const angle = (Math.PI / 3) * i - Math.PI / 2;
        const px = x - 15 + 8 * Math.cos(angle);
        const py = y + 8 * Math.sin(angle);
        if (i === 0) ctx.moveTo(px, py);
        else ctx.lineTo(px, py);
    }
    ctx.closePath();
    ctx.fill();

    // Text
    ctx.fillStyle = '#F0E6D2';
    ctx.font = '18px Arial, sans-serif';
    ctx.textAlign = 'left';
    ctx.fillText(text, x, y + 6);
}

function drawCornerDecoration(x, y, dir) {
    ctx.strokeStyle = '#C89B3C';
    ctx.lineWidth = 2;

    ctx.beginPath();
    ctx.moveTo(x, y + dir * 30);
    ctx.lineTo(x, y);
    ctx.lineTo(x + dir * 30, y);
    ctx.stroke();

    ctx.fillStyle = '#C89B3C';
    ctx.beginPath();
    ctx.arc(x + dir * 5, y + dir * 5, 3, 0, Math.PI * 2);
    ctx.fill();
}

// Generate the feature graphic
drawFeatureGraphic();

// Save as PNG
const buffer = canvas.toBuffer('image/png');
const outputPath = path.join(__dirname, 'feature_graphic_1024x500.png');
fs.writeFileSync(outputPath, buffer);

console.log('✅ Feature Graphic başarıyla oluşturuldu!');
console.log('📁 Dosya: ' + outputPath);
console.log('📐 Boyut: 1024x500 piksel');
