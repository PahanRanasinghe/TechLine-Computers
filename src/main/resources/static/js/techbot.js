const techbotPanel = document.getElementById('techbot-panel');
const techbotFab = document.getElementById('techbot-fab');
const techbotMessages = document.getElementById('techbot-messages');
const techbotInput = document.getElementById('techbot-input');
const techbotSendBtn = document.getElementById('techbot-send');
let techbotOpen = false;
let techbotInitialized = false;

function toggleTechBot() {
    techbotOpen = !techbotOpen;
    if (techbotOpen) {
        techbotPanel.style.display = 'flex';
        // Trigger animation on next frame
        requestAnimationFrame(() => {
            techbotPanel.classList.add('open');
        });
        techbotFab.classList.add('active');
        techbotFab.textContent = '✕';
        if (!techbotInitialized) {
            addBotMessage("Hello! I'm your AI Assistant!\n\nI can help you with:\n• Product prices\n• Specs & performance info\n• Stock availability\n• General PC hardware advice\n\nWhat would you like to know?");
            techbotInitialized = true;
        }
        setTimeout(() => techbotInput.focus(), 400);
    } else {
        techbotPanel.classList.remove('open');
        setTimeout(() => {
            techbotPanel.style.display = 'none';
        }, 350);
        techbotFab.classList.remove('active');
        techbotFab.textContent = '💬';
    }
}

function addBotMessage(text) {
    const div = document.createElement('div');
    div.className = 'techbot-msg bot';
    div.innerHTML = formatBotText(text);
    techbotMessages.appendChild(div);
    techbotMessages.scrollTop = techbotMessages.scrollHeight;
}

function addUserMessage(text) {
    const div = document.createElement('div');
    div.className = 'techbot-msg user';
    div.textContent = text;
    techbotMessages.appendChild(div);
    techbotMessages.scrollTop = techbotMessages.scrollHeight;
}

function showTyping() {
    const div = document.createElement('div');
    div.className = 'techbot-typing';
    div.id = 'techbot-typing-indicator';
    div.innerHTML = '<span></span><span></span><span></span>';
    techbotMessages.appendChild(div);
    techbotMessages.scrollTop = techbotMessages.scrollHeight;
}

function hideTyping() {
    const el = document.getElementById('techbot-typing-indicator');
    if (el) el.remove();
}

function escapeHTML(str) {
    return str.replace(/[&<>'"]/g, 
        tag => ({
            '&': '&amp;',
            '<': '&lt;',
            '>': '&gt;',
            "'": '&#39;',
            '"': '&quot;'
        }[tag]));
}

function formatBotText(text) {
    // Escape first to prevent XSS
    text = escapeHTML(text);
    // Simple markdown-like formatting
    return text
        .replace(/\*\*(.*?)\*\*/g, '<strong>$1</strong>')
        .replace(/\_(.*?)\_/g, '<em>$1</em>')
        .replace(/\n/g, '<br>')
        .replace(/• /g, '&bull; ');
}

async function sendTechBotMessage() {
    const msg = techbotInput.value.trim();
    if (!msg) return;

    addUserMessage(msg);
    techbotInput.value = '';
    techbotInput.disabled = true;
    techbotSendBtn.disabled = true;
    showTyping();

    try {
        const response = await fetch('/api/chatbot', {
            method: 'POST',
            headers: { 'Content-Type': 'application/json' },
            body: JSON.stringify({ message: msg })
        });

        hideTyping();

        if (response.ok) {
            const data = await response.json();
            addBotMessage(data.reply);
        } else {
            addBotMessage("⚠️ Sorry, I'm having trouble right now. Please try again in a moment!");
        }
    } catch (err) {
        hideTyping();
        addBotMessage("⚠️ Could not connect to TechBot. Please check your connection and try again.");
    }

    techbotInput.disabled = false;
    techbotSendBtn.disabled = false;
    techbotInput.focus();
}
