/**
 * RK Fruit and Company & Jaiswal Fruit and Company — Interactive Frontend Pro Script
 * Powers: Theme Switcher, Pop Sound FX, 3D Card Tilt + Spotlight,
 * Emoji Confetti Burst, Scroll Reveal, Fruit Filter & Search,
 * Pick Tips, Seasonal Guide Tabs, Fruit Personality Quiz,
 * Savage Fal Gyan Generator, and WhatsApp Order Cart
 */
document.addEventListener('DOMContentLoaded', () => {
    const shopCfg = window.RK_SHOP || {
        whatsappRaw: '916386643860',
        brandName: 'RK Fruit and Company & Jaiswal Fruit and Company',
        gyanQuotes: []
    };

    const CART_KEY = 'rk_jaiswal_cart_v1';
    const THEME_KEY = 'rk_jaiswal_theme_v1';
    const UNITS = ['kg', 'दर्जन', 'पीस', 'बॉक्स', 'पेटी', 'बास्केट', 'हैम्पर', 'पैक'];

    const SAVAGE_TOASTS = [
        (e, n) => `${e} ${n} टोकरी में गया — मॉल वाले रो रहे हैं! 😂`,
        (e, n) => `${e} ${n} ऐड हो गया! तबीयत भी खुश, घरवाले भी खुश!`,
        (e, n) => `${e} ${n} डन भाई! अब बस WhatsApp मारना बाकी है 🔥`,
        (e, n) => `${e} ${n} चुन लिया — तेरी चॉइस एकदम VIP है बॉस! 😎`,
        (e, n) => `${e} ${n} अंदर गया — ज़ीरो वैक्स, फुल स्वैग!`
    ];

    const QUIZ_RESULTS = {
        king: {
            id: 'aam',
            emoji: '🥭',
            name: 'दशहरी / अल्फांसो आम (King of Mangoes)',
            unit: 'kg',
            title: 'देवरिया वाला दशहरी आम! 👑',
            roast: 'तुम कहीं भी पहुँचो, अटेंशन अपने आप खिंच आती है। लोग डाइट की कसम खाकर बैठते हैं — पर तुम्हें देखते ही सबकी कसम टूट जाती है!'
        },
        exotic: {
            id: 'dragon-fruit',
            emoji: '🐉',
            name: 'ड्रैगन फ्रूट (Dragon Fruit)',
            unit: 'पीस',
            title: 'VIP ड्रैगन फ्रूट! 📸',
            roast: 'बाहर से फुल ग्लैमर और अलग लेवल का स्वैग, अंदर से एकदम कूल! स्टोरी डालते ही रिश्तेदारों का “ये कहाँ मिलता है?” वाला मैसेज पक्का!'
        },
        gym: {
            id: 'kiwi',
            emoji: '🥝',
            name: 'इंपोर्टेड कीवी (Fresh Green Kiwi)',
            unit: 'बॉक्स',
            title: 'पावर-पैक्ड कीवी ब्रो! 💪',
            roast: 'साइज देखके कोई हल्के में मत ले — एनर्जी और इम्यूनिटी दोनों में फुल बाहुबली! (अब बस ‘सोमवार से जिम’ वाला बहाना बंद कर दे भाई!)'
        },
        chill: {
            id: 'tarbooz',
            emoji: '🍉',
            name: 'लाल तरबूज (Juicy Watermelon)',
            unit: 'पीस',
            title: 'चिल्ड लाल तरबूज! 🍉',
            roast: 'फालतू ड्रामा से दूर, एकदम ठंडा और मीठा दिल! धूप हो या टेंशन — तुमको देखकर सामने वाले का दिमाग अपने आप कूल हो जाता है।'
        }
    };

    let cart = loadCart();
    let orderType = 'थोक (दुकान / मंडी)';
    let toastTimer = null;
    let toastCounter = 0;
    let soundOn = false;
    let audioCtx = null;

    if (window.lucide && typeof window.lucide.createIcons === 'function') {
        window.lucide.createIcons();
    }

    initThemeToggle();
    initSoundToggle();
    initScrollReveal();
    initTiltAndSpotlight();
    initFruitFilters();
    initPickTips();
    initSeasonTabs();
    initFruitQuiz();
    initFalGyan();
    initCartDrawer();
    renderCart();

    /* ---------- Optional Pop Sound FX (OFF by default) ---------- */
    function initSoundToggle() {
        const btn = document.getElementById('sound-toggle-btn');
        const onIcon = document.getElementById('sound-on-icon');
        const offIcon = document.getElementById('sound-off-icon');
        if (!btn) return;

        btn.addEventListener('click', () => {
            soundOn = !soundOn;
            if (onIcon && offIcon) {
                onIcon.classList.toggle('hidden', !soundOn);
                offIcon.classList.toggle('hidden', soundOn);
            }
            if (soundOn) {
                playPop(620);
                showToast('मस्ती साउंड ON! 🔊');
            } else {
                showToast('मस्ती साउंड OFF! 🤫');
            }
        });
    }

    function playPop(freq = 540) {
        if (!soundOn) return;
        try {
            const AudioCtx = window.AudioContext || window.webkitAudioContext;
            if (!AudioCtx) return;
            if (!audioCtx) audioCtx = new AudioCtx();
            if (audioCtx.state === 'suspended') audioCtx.resume();

            const osc = audioCtx.createOscillator();
            const gain = audioCtx.createGain();
            osc.type = 'triangle';
            osc.frequency.setValueAtTime(freq, audioCtx.currentTime);
            osc.frequency.exponentialRampToValueAtTime(freq * 1.45, audioCtx.currentTime + 0.08);
            gain.gain.setValueAtTime(0.08, audioCtx.currentTime);
            gain.gain.exponentialRampToValueAtTime(0.001, audioCtx.currentTime + 0.14);
            osc.connect(gain);
            gain.connect(audioCtx.destination);
            osc.start();
            osc.stop(audioCtx.currentTime + 0.14);
        } catch (_) {
            // ignore audio errors
        }
    }

    /* ---------- Emoji Burst Confetti ---------- */
    function spawnFruitBurst(x, y, emoji = '🥭') {
        const pool = [emoji, '✨', '🍃', '🔥', '💛'];
        const count = 10;
        for (let i = 0; i < count; i++) {
            const el = document.createElement('span');
            el.className = 'fruit-particle';
            el.textContent = pool[i % pool.length];
            el.style.left = `${x}px`;
            el.style.top = `${y}px`;
            const angle = (Math.PI * 2 * i) / count + (Math.random() - 0.5) * 0.4;
            const dist = 56 + Math.random() * 68;
            el.style.setProperty('--dx', `${Math.cos(angle) * dist}px`);
            el.style.setProperty('--dy', `${Math.sin(angle) * dist - 28}px`);
            el.style.setProperty('--rot', `${(Math.random() - 0.5) * 180}deg`);
            document.body.appendChild(el);
            setTimeout(() => el.remove(), 950);
        }
    }

    /* ---------- Scroll Reveal ---------- */
    function initScrollReveal() {
        const items = document.querySelectorAll('.reveal');
        if (!items.length) return;
        if (!('IntersectionObserver' in window)) {
            items.forEach(el => el.classList.add('visible'));
            return;
        }
        const obs = new IntersectionObserver(entries => {
            entries.forEach(entry => {
                if (entry.isIntersecting) {
                    entry.target.classList.add('visible');
                    obs.unobserve(entry.target);
                }
            });
        }, { threshold: 0.1 });
        items.forEach(el => obs.observe(el));
    }

    /* ---------- 3D Card Tilt & Cursor Specular Spotlight (Desktop only) ---------- */
    function initTiltAndSpotlight() {
        const canHover = window.matchMedia('(hover: hover) and (pointer: fine)').matches;
        if (!canHover) return;

        document.querySelectorAll('.tilt-card').forEach(card => {
            card.addEventListener('mousemove', e => {
                const rect = card.getBoundingClientRect();
                const x = e.clientX - rect.left;
                const y = e.clientY - rect.top;
                card.style.setProperty('--mx', `${x}px`);
                card.style.setProperty('--my', `${y}px`);
                const rx = ((y / rect.height) - 0.5) * -5;
                const ry = ((x / rect.width) - 0.5) * 5;
                card.style.transform = `perspective(900px) rotateX(${rx}deg) rotateY(${ry}deg) translateY(-4px)`;
            });

            card.addEventListener('mouseleave', () => {
                card.style.transform = '';
            });
        });
    }

    /* ---------- Theme Toggle ---------- */
    function initThemeToggle() {
        const html = document.documentElement;
        const btn = document.getElementById('theme-toggle-btn');
        const sun = document.getElementById('theme-sun-icon');
        const moon = document.getElementById('theme-moon-icon');

        const saved = localStorage.getItem(THEME_KEY) || 'light';
        applyTheme(saved);

        if (btn) {
            btn.addEventListener('click', () => {
                const next = html.getAttribute('data-theme') === 'dark' ? 'light' : 'dark';
                applyTheme(next);
                localStorage.setItem(THEME_KEY, next);
                playPop(next === 'dark' ? 420 : 660);
            });
        }

        function applyTheme(theme) {
            html.setAttribute('data-theme', theme);
            if (sun && moon) {
                if (theme === 'dark') {
                    sun.classList.remove('hidden');
                    moon.classList.add('hidden');
                } else {
                    sun.classList.add('hidden');
                    moon.classList.remove('hidden');
                }
            }
        }
    }

    /* ---------- Toast Helper ---------- */
    function showToast(msg) {
        const el = document.getElementById('orchard-toast');
        if (!el) return;
        el.textContent = msg;
        el.classList.add('show');
        clearTimeout(toastTimer);
        toastTimer = setTimeout(() => el.classList.remove('show'), 2500);
    }

    /* ---------- Fruit Filter & Live Search ---------- */
    function initFruitFilters() {
        const buttons = document.querySelectorAll('.fruit-filter-btn');
        const cards = document.querySelectorAll('.fruit-card');
        const searchInput = document.getElementById('fruit-search');
        const emptyState = document.getElementById('fruit-empty-state');

        if (!cards.length) return;

        let activeCat = 'all';

        function applyFilters() {
            const q = (searchInput ? searchInput.value : '').trim().toLowerCase();
            let visibleCount = 0;

            cards.forEach(card => {
                const cat = card.getAttribute('data-category');
                const haystack = card.getAttribute('data-search') || '';
                const matchCat = activeCat === 'all' || cat === activeCat;
                const matchSearch = !q || haystack.includes(q);
                const show = matchCat && matchSearch;
                card.classList.toggle('hidden', !show);
                if (show) visibleCount++;
            });

            if (emptyState) {
                emptyState.classList.toggle('hidden', visibleCount > 0);
            }
        }

        buttons.forEach(btn => {
            btn.addEventListener('click', () => {
                buttons.forEach(b => b.classList.remove('active'));
                btn.classList.add('active');
                activeCat = btn.getAttribute('data-category') || 'all';
                playPop(500);
                applyFilters();
            });
        });

        if (searchInput) {
            searchInput.addEventListener('input', applyFilters);
        }
    }

    /* ---------- Pick Tip Accordions ---------- */
    function initPickTips() {
        document.querySelectorAll('.tip-toggle-btn').forEach(btn => {
            btn.addEventListener('click', () => {
                const content = btn.nextElementSibling;
                const chevron = btn.querySelector('.tip-chevron');
                if (!content) return;
                const isHidden = content.classList.contains('hidden');
                content.classList.toggle('hidden', !isHidden);
                if (chevron) {
                    chevron.style.transform = isHidden ? 'rotate(180deg)' : 'rotate(0deg)';
                }
            });
        });
    }

    /* ---------- Seasonal Guide Tabs ---------- */
    function initSeasonTabs() {
        const tabs = document.querySelectorAll('.season-tab-btn');
        const panels = document.querySelectorAll('.season-panel');
        if (!tabs.length) return;

        tabs.forEach(tab => {
            tab.addEventListener('click', () => {
                const seasonId = tab.getAttribute('data-season');
                tabs.forEach(t => t.classList.remove('active'));
                tab.classList.add('active');
                panels.forEach(p => {
                    p.classList.toggle('hidden', p.id !== `season-panel-${seasonId}`);
                });
                playPop(560);
            });
        });
    }

    /* ---------- Interactive Fruit Personality Quiz ---------- */
    function initFruitQuiz() {
        const options = document.getElementById('quiz-options');
        const resultBox = document.getElementById('quiz-result');
        const resetBtn = document.getElementById('quiz-reset-btn');
        const emojiEl = document.getElementById('quiz-result-emoji');
        const titleEl = document.getElementById('quiz-result-title');
        const roastEl = document.getElementById('quiz-result-roast');
        const addBtn = document.getElementById('quiz-add-btn');
        const shareBtn = document.getElementById('quiz-share-btn');
        if (!options || !resultBox) return;

        let currentResult = null;

        options.querySelectorAll('.quiz-btn').forEach(btn => {
            btn.addEventListener('click', e => {
                const key = btn.getAttribute('data-quiz');
                const res = QUIZ_RESULTS[key];
                if (!res) return;
                currentResult = res;

                emojiEl.textContent = res.emoji;
                titleEl.textContent = res.title;
                roastEl.textContent = res.roast;

                const shareMsg = `मेरा फल Personality निकला: ${res.title}\n${res.roast}\n\nतू भी चेक कर — RK Fruit and Company & Jaiswal Fruit and Company, देवरिया (274001)! 🍎\nWhatsApp: +91 63866 43860`;
                if (shareBtn) shareBtn.href = `https://wa.me/?text=${encodeURIComponent(shareMsg)}`;

                options.classList.add('hidden');
                resultBox.classList.remove('hidden');
                if (resetBtn) resetBtn.classList.remove('hidden');

                playPop(720);
                spawnFruitBurst(e.clientX || window.innerWidth / 2, e.clientY || window.innerHeight / 2, res.emoji);
            });
        });

        if (addBtn) {
            addBtn.addEventListener('click', e => {
                if (!currentResult) return;
                addToCart({
                    id: currentResult.id,
                    name: currentResult.name,
                    unit: currentResult.unit,
                    emoji: currentResult.emoji
                }, e.clientX, e.clientY);
            });
        }

        if (resetBtn) {
            resetBtn.addEventListener('click', () => {
                resultBox.classList.add('hidden');
                options.classList.remove('hidden');
                resetBtn.classList.add('hidden');
                playPop(460);
            });
        }
    }

    /* ---------- Funny Savage Fal Gyan Generator ---------- */
    function initFalGyan() {
        const textEl = document.getElementById('fal-gyan-text');
        const nextBtn = document.getElementById('next-gyan-btn');
        const shareBtn = document.getElementById('share-gyan-btn');
        const counterEl = document.getElementById('gyan-counter');
        if (!textEl || !nextBtn) return;

        let localIdx = 0;

        function updateShareLink(quote) {
            if (!shareBtn) return;
            const msg = `${quote}\n\n— RK Fruit and Company & Jaiswal Fruit and Company, देवरिया - 274001 (Est. 2019)\nथोक ऑर्डर के लिए WhatsApp: +91 63866 43860`;
            shareBtn.href = `https://wa.me/?text=${encodeURIComponent(msg)}`;
        }

        updateShareLink(textEl.textContent.trim());

        nextBtn.addEventListener('click', async e => {
            textEl.style.opacity = '0';
            let quote = null;
            let idxLabel = null;
            let totalLabel = null;

            try {
                const res = await fetch('/api/gyan', { headers: { Accept: 'application/json' } });
                if (res.ok) {
                    const data = await res.json();
                    quote = data.quote;
                    idxLabel = data.index;
                    totalLabel = data.total;
                }
            } catch (_) {
                // fallback below
            }

            if (!quote && shopCfg.gyanQuotes && shopCfg.gyanQuotes.length) {
                localIdx = (localIdx + 1) % shopCfg.gyanQuotes.length;
                quote = shopCfg.gyanQuotes[localIdx];
                idxLabel = String(localIdx + 1);
                totalLabel = String(shopCfg.gyanQuotes.length);
            }

            playPop(640);
            const rect = nextBtn.getBoundingClientRect();
            spawnFruitBurst(e.clientX || rect.left + rect.width / 2, e.clientY || rect.top, '🔥');

            setTimeout(() => {
                if (quote) {
                    textEl.textContent = quote;
                    updateShareLink(quote);
                }
                if (counterEl && idxLabel && totalLabel) {
                    counterEl.textContent = `ज्ञान #${idxLabel} / ${totalLabel}`;
                }
                textEl.style.opacity = '1';
            }, 170);
        });
    }

    /* ---------- WhatsApp Order Cart ---------- */
    function loadCart() {
        try {
            const raw = localStorage.getItem(CART_KEY);
            return raw ? JSON.parse(raw) : [];
        } catch (_) {
            return [];
        }
    }

    function saveCart() {
        try {
            localStorage.setItem(CART_KEY, JSON.stringify(cart));
        } catch (_) {
            // ignore storage errors
        }
    }

    function addToCart(item, x, y) {
        const existing = cart.find(c => c.id === item.id);
        if (existing) {
            existing.qty += 1;
        } else {
            cart.push({ ...item, qty: 1 });
        }
        saveCart();
        renderCart();
        bumpBadge();
        playPop(600);
        if (typeof x === 'number' && typeof y === 'number' && x > 0) {
            spawnFruitBurst(x, y, item.emoji);
        }
        const shortName = item.name.split(' (')[0];
        const fn = SAVAGE_TOASTS[toastCounter++ % SAVAGE_TOASTS.length];
        showToast(fn(item.emoji, shortName));
    }

    function bumpBadge() {
        const badge = document.getElementById('cart-count-badge');
        if (!badge) return;
        badge.classList.remove('bump');
        void badge.offsetWidth;
        badge.classList.add('bump');
    }

    function openCart() {
        const backdrop = document.getElementById('cart-backdrop');
        const panel = document.getElementById('cart-panel');
        if (backdrop && panel) {
            backdrop.classList.add('open');
            panel.classList.add('open');
            document.body.style.overflow = 'hidden';
        }
    }

    function closeCart() {
        const backdrop = document.getElementById('cart-backdrop');
        const panel = document.getElementById('cart-panel');
        if (backdrop && panel) {
            backdrop.classList.remove('open');
            panel.classList.remove('open');
            document.body.style.overflow = '';
        }
    }

    function initCartDrawer() {
        const openBtn = document.getElementById('open-cart-btn');
        const mobileOpenBtn = document.getElementById('mobile-open-cart-btn');
        const closeBtn = document.getElementById('close-cart-btn');
        const backdrop = document.getElementById('cart-backdrop');
        const clearBtn = document.getElementById('clear-cart-btn');
        const sendBtn = document.getElementById('send-whatsapp-btn');

        if (openBtn) openBtn.addEventListener('click', openCart);
        if (mobileOpenBtn) mobileOpenBtn.addEventListener('click', openCart);
        if (closeBtn) closeBtn.addEventListener('click', closeCart);
        if (backdrop) backdrop.addEventListener('click', closeCart);

        document.addEventListener('keydown', e => {
            if (e.key === 'Escape') closeCart();
        });

        document.querySelectorAll('.add-to-cart-btn').forEach(btn => {
            btn.addEventListener('click', e => {
                const card = btn.closest('.fruit-card');
                if (!card) return;
                addToCart({
                    id: card.getAttribute('data-id'),
                    name: card.getAttribute('data-name'),
                    unit: card.getAttribute('data-unit') || 'kg',
                    emoji: card.getAttribute('data-emoji') || '🍎'
                }, e.clientX, e.clientY);
            });
        });

        const orderTypeBtns = document.querySelectorAll('.order-type-btn');
        orderTypeBtns.forEach(btn => {
            btn.addEventListener('click', () => {
                orderTypeBtns.forEach(b => b.classList.remove('active'));
                btn.classList.add('active');
                orderType = btn.getAttribute('data-order-type') || 'थोक (दुकान / मंडी)';
            });
        });

        if (clearBtn) {
            clearBtn.addEventListener('click', () => {
                cart = [];
                saveCart();
                renderCart();
                showToast('टोकरी पूरी झड़ गई! 🧺');
            });
        }

        if (sendBtn) {
            sendBtn.addEventListener('click', () => {
                const nameInput = document.getElementById('cust-name');
                const citySelect = document.getElementById('cust-city');
                const noteInput = document.getElementById('cust-note');

                const name = nameInput ? nameInput.value.trim() : '';
                const city = citySelect ? citySelect.value : 'Deoria';
                const note = noteInput ? noteInput.value.trim() : '';

                if (!cart.length) {
                    showToast('अरे पहले कुछ फल टोकरी में डालो भाई! 🥭');
                    return;
                }

                if (!name) {
                    showToast('नाम तो लिख दो बॉस! ✍️');
                    if (nameInput) nameInput.focus();
                    return;
                }

                const lines = [
                    `नमस्ते *${shopCfg.brandName}*! 🍎🥭`,
                    ``,
                    `*नया फल ऑर्डर / रेट पूछताछ*`,
                    `👤 नाम: ${name}`,
                    `📦 प्रकार: ${orderType}`,
                    `📍 शहर / डिलीवरी: ${city}`,
                    ``,
                    `*फलों की लिस्ट:*`
                ];

                cart.forEach((item, i) => {
                    lines.push(`${i + 1}. ${item.emoji} ${item.name} — *${item.qty} ${item.unit}*`);
                });

                if (note) {
                    lines.push(``);
                    lines.push(`📝 नोट: ${note}`);
                }

                lines.push(``);
                lines.push(`कृपया आज का ताज़ा रेट और डिलीवरी टाइम कन्फर्म करें। धन्यवाद! 🙏`);

                const url = `https://wa.me/${shopCfg.whatsappRaw}?text=${encodeURIComponent(lines.join('\n'))}`;
                window.open(url, '_blank', 'noopener');
            });
        }
    }

    function renderCart() {
        const container = document.getElementById('cart-items-container');
        const badge = document.getElementById('cart-count-badge');
        const mobileBadge = document.getElementById('mobile-cart-count');

        const totalItems = cart.reduce((sum, item) => sum + item.qty, 0);
        if (badge) badge.textContent = String(totalItems);
        if (mobileBadge) mobileBadge.textContent = String(totalItems);

        if (!container) return;

        if (!cart.length) {
            container.innerHTML = `
                <div class="h-full min-h-[220px] flex flex-col items-center justify-center text-center space-y-3 py-10">
                    <div class="w-16 h-16 rounded-2xl bg-subtle-theme border border-theme flex items-center justify-center text-4xl">🧺</div>
                    <p class="font-black text-base text-primary-theme">आपकी टोकरी अभी खाली है!</p>
                    <p class="text-xs text-muted-theme max-w-[240px] leading-relaxed">वापस जाकर अपने पसंदीदा फल चुनो और <strong>“टोकरी में डालो”</strong> दबाओ।</p>
                </div>
            `;
            return;
        }

        container.innerHTML = cart.map((item, idx) => {
            const unitOptions = UNITS.map(u =>
                `<option value="${u}" ${u === item.unit ? 'selected' : ''}>${u}</option>`
            ).join('');

            return `
                <div class="rounded-2xl bg-subtle-theme border border-theme p-3.5 space-y-2.5">
                    <div class="flex items-start justify-between gap-2">
                        <div class="flex items-center gap-2.5 min-w-0">
                            <span class="text-2xl shrink-0">${item.emoji}</span>
                            <p class="font-bold text-xs sm:text-sm text-primary-theme leading-snug">${item.name}</p>
                        </div>
                        <button type="button" data-remove="${idx}" aria-label="Remove" class="cart-remove-btn text-rose-500 hover:text-rose-600 p-1 rounded-lg hover:bg-rose-500/10 cursor-pointer">
                            <svg xmlns="http://www.w3.org/2000/svg" class="w-4 h-4" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2" stroke-linecap="round" stroke-linejoin="round"><path d="M3 6h18"/><path d="M19 6v14c0 1-1 2-2 2H7c-1 0-2-1-2-2V6"/><path d="M8 6V4c0-1 1-2 2-2h4c1 0 2 1 2 2v2"/></svg>
                        </button>
                    </div>
                    <div class="flex items-center justify-between gap-2">
                        <div class="inline-flex items-center rounded-xl bg-surface-strong border border-theme overflow-hidden">
                            <button type="button" data-dec="${idx}" class="cart-dec-btn px-3 py-1.5 font-black text-sm text-primary-theme hover:bg-emerald-500/10 cursor-pointer">−</button>
                            <span class="px-3 py-1.5 font-mono font-bold text-xs text-primary-theme min-w-[2.2rem] text-center">${item.qty}</span>
                            <button type="button" data-inc="${idx}" class="cart-inc-btn px-3 py-1.5 font-black text-sm text-primary-theme hover:bg-emerald-500/10 cursor-pointer">+</button>
                        </div>
                        <select data-unit-idx="${idx}" class="cart-unit-select px-2.5 py-1.5 rounded-xl bg-surface-strong border border-theme text-xs font-bold text-primary-theme focus:outline-none focus:ring-2 focus:ring-emerald-500/40 cursor-pointer">
                            ${unitOptions}
                        </select>
                    </div>
                </div>
            `;
        }).join('');

        container.querySelectorAll('.cart-inc-btn').forEach(btn => {
            btn.addEventListener('click', () => {
                const i = Number(btn.getAttribute('data-inc'));
                if (cart[i]) {
                    cart[i].qty += 1;
                    saveCart();
                    renderCart();
                }
            });
        });

        container.querySelectorAll('.cart-dec-btn').forEach(btn => {
            btn.addEventListener('click', () => {
                const i = Number(btn.getAttribute('data-dec'));
                if (!cart[i]) return;
                if (cart[i].qty > 1) {
                    cart[i].qty -= 1;
                } else {
                    cart.splice(i, 1);
                }
                saveCart();
                renderCart();
            });
        });

        container.querySelectorAll('.cart-remove-btn').forEach(btn => {
            btn.addEventListener('click', () => {
                const i = Number(btn.getAttribute('data-remove'));
                cart.splice(i, 1);
                saveCart();
                renderCart();
            });
        });

        container.querySelectorAll('.cart-unit-select').forEach(sel => {
            sel.addEventListener('change', () => {
                const i = Number(sel.getAttribute('data-unit-idx'));
                if (cart[i]) {
                    cart[i].unit = sel.value;
                    saveCart();
                }
            });
        });
    }
});
