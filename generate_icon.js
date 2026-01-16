const { createCanvas } = require('canvas');
const fs = require('fs');
const path = require('path');

const canvas = createCanvas(512, 512);
const ctx = canvas.getContext('2d');

function drawIcon() {
    // Background gradient
    const bgGradient = ctx.createRadialGradient(256, 256, 0, 256, 256, 360);
    bgGradient.addColorStop(0, '#1E2328');
    bgGradient.addColorStop(1, '#010A13');
    ctx.fillStyle = bgGradient;
    ctx.fillRect(0, 0, 512, 512);

    // Gold glow
    const goldGlow = ctx.createRadialGradient(256, 256, 0, 256, 256, 220);
    goldGlow.addColorStop(0, 'rgba(200, 155, 60, 0.15)');
    goldGlow.addColorStop(0.7, 'rgba(200, 155, 60, 0.05)');
    goldGlow.addColorStop(1, 'rgba(200, 155, 60, 0)');
    ctx.fillStyle = goldGlow;
    ctx.beginPath();
    ctx.arc(256, 256, 220, 0, Math.PI * 2);
    ctx.fill();

    // Outer rune circle
    ctx.strokeStyle = 'rgba(200, 155, 60, 0.5)';
    ctx.lineWidth = 3;
    ctx.beginPath();
    ctx.arc(256, 270, 145, 0, Math.PI * 2);
    ctx.stroke();

    // Inner ring
    ctx.strokeStyle = 'rgba(200, 155, 60, 0.25)';
    ctx.lineWidth = 1.5;
    ctx.beginPath();
    ctx.arc(256, 270, 115, 0, Math.PI * 2);
    ctx.stroke();

    // Rune marks
    ctx.fillStyle = '#C89B3C';
    drawDiamond(256, 127, 8, 12);
    drawDiamond(256, 413, 8, 12);
    drawDiamond(113, 270, 12, 8);
    drawDiamond(399, 270, 12, 8);

    // LoL Text with shadow
    ctx.shadowColor = 'rgba(0, 0, 0, 0.5)';
    ctx.shadowBlur = 8;
    ctx.shadowOffsetY = 4;

    // L (first)
    ctx.fillStyle = '#C89B3C';
    ctx.fillRect(168, 75, 16, 55);
    ctx.fillRect(168, 115, 42, 15);

    // o
    ctx.lineWidth = 12;
    ctx.strokeStyle = '#C89B3C';
    ctx.beginPath();
    ctx.arc(256, 102, 22, 0, Math.PI * 2);
    ctx.stroke();

    // L (last)
    ctx.fillStyle = '#C89B3C';
    ctx.fillRect(302, 75, 16, 55);
    ctx.fillRect(302, 115, 42, 15);

    ctx.shadowColor = 'transparent';
    ctx.shadowBlur = 0;
    ctx.shadowOffsetY = 0;

    // Draw swords
    drawSword(-45);
    drawSword(45);

    // Hextech Crystal
    drawCrystal();

    // Sparkles
    drawSparkles();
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

    // Shadow
    ctx.shadowColor = 'rgba(0, 0, 0, 0.5)';
    ctx.shadowBlur = 8;
    ctx.shadowOffsetY = 4;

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

    ctx.fillStyle = 'rgba(240, 230, 210, 0.6)';
    ctx.beginPath();
    ctx.arc(253, 370, 3, 0, Math.PI * 2);
    ctx.fill();

    ctx.shadowColor = 'transparent';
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

function drawSparkles() {
    ctx.fillStyle = 'rgba(10, 200, 185, 0.7)';
    drawDiamond(312, 270, 14, 10);
    drawDiamond(200, 270, 14, 10);
    drawDiamond(256, 205, 14, 14);
    drawDiamond(256, 335, 14, 14);

    ctx.fillStyle = 'rgba(10, 200, 185, 0.5)';
    ctx.beginPath();
    ctx.arc(320, 240, 3, 0, Math.PI * 2);
    ctx.fill();
    ctx.beginPath();
    ctx.arc(192, 300, 3, 0, Math.PI * 2);
    ctx.fill();

    ctx.fillStyle = 'rgba(200, 155, 60, 0.5)';
    ctx.beginPath();
    ctx.arc(290, 330, 2, 0, Math.PI * 2);
    ctx.fill();
    ctx.beginPath();
    ctx.arc(222, 230, 2, 0, Math.PI * 2);
    ctx.fill();
}

// Generate the icon
drawIcon();

// Save as PNG
const buffer = canvas.toBuffer('image/png');
const outputPath = path.join(__dirname, 'summoners_toolkit_512x512.png');
fs.writeFileSync(outputPath, buffer);

console.log('✅ PNG başarıyla oluşturuldu!');
console.log('📁 Dosya: ' + outputPath);
console.log('📐 Boyut: 512x512 piksel');
