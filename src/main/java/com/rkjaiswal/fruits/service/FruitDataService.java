package com.rkjaiswal.fruits.service;

import com.rkjaiswal.fruits.model.DeliveryArea;
import com.rkjaiswal.fruits.model.FruitItem;
import com.rkjaiswal.fruits.model.GuaranteePillar;
import com.rkjaiswal.fruits.model.OwnerProfile;
import com.rkjaiswal.fruits.model.SeasonGuide;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
public class FruitDataService {

    public Map<String, String> getShopInfo() {
        return Map.ofEntries(
                Map.entry("brandName", "RK Fruit and Company & Jaiswal Fruit and Company"),
                Map.entry("shortName", "RK & Jaiswal Fruit Co."),
                Map.entry("hindiBrand", "आर.के. फ्रूट एंड कंपनी एंड जायसवाल फ्रूट एंड कंपनी"),
                Map.entry("tagline", "2019 से देवरिया के भरोसेमंद थोक फल विक्रेता — ताज़गी ऐसी कि मंडी वाले भी सलाम करें!"),
                Map.entry("establishedYear", "2019"),
                Map.entry("ownersLine", "Ashok Jaiswal Ji & Rahul Jaiswal Ji"),
                Map.entry("address", "Barhaj Road, Near Government ITI College, Deoria, Uttar Pradesh - 274001"),
                Map.entry("hindiAddress", "बरहज रोड, सरकारी ITI कॉलेज के पास, देवरिया (उ.प्र.) - 274001"),
                Map.entry("timings", "मासिक बंदी: हर महीने की 15 और 30/31 तारीख"),
                Map.entry("pincode", "274001"),
                Map.entry("phoneDisplay", "+91 63866 43860"),
                Map.entry("phoneRaw", "6386643860"),
                Map.entry("whatsappRaw", "916386643860"),
                Map.entry("email", "rkj9125@gmail.com"),
                Map.entry("instagramUrl", "https://www.instagram.com/rahuljaiswal3203?dmpr=emp1YXcwczY1ZjAy"),
                Map.entry("instagramHandle", "@rahuljaiswal3203"),
                Map.entry("mapsUrl", "https://www.google.com/maps/search/?api=1&query=Government+ITI+College+Barhaj+Road+Deoria+Uttar+Pradesh+274001"),
                Map.entry("mapsEmbedUrl", "https://maps.google.com/maps?q=Government%20ITI%20College%20Barhaj%20Road%20Deoria%20Uttar%20Pradesh%20274001&t=&z=15&ie=UTF8&iwloc=&output=embed"),
                // Creator / Developer Credit
                Map.entry("makerName", "Akshat Jaiswal"),
                Map.entry("makerRole", "System Architect"),
                Map.entry("makerLinkedin", "https://www.linkedin.com/in/ialexjx/"),
                Map.entry("makerQuote", "System Architect")
        );
    }

    public List<Map<String, String>> getSavageComparisons() {
        return List.of(
                Map.of(
                        "topic", "फलों की चमक",
                        "others", "मोम (Wax) लगाकर ऐसे चमकाते हैं जैसे दूल्हे की कार हो 🚗",
                        "ours", "असली नेचुरल चमक — धोकर खाओ, होंठ नहीं चमकेगा, सेहत चमकेगी! ✨"
                ),
                Map.of(
                        "topic", "आज का भाव (Rate)",
                        "others", "वेबसाइट पे 6 महीने पुराना रेट दिखाकर दुकान पे झटका देते हैं 😵",
                        "ours", "सीधी बात: वेबसाइट पे पुराना रेट नहीं — WhatsApp करो और आज का लाइव भाव लो! 📞"
                ),
                Map.of(
                        "topic", "तराजू & ईमानदारी",
                        "others", "1 किलो में 900 ग्राम और ऊपर से 2 सड़े पीस फ्री में ठूस देते हैं 🤡",
                        "ours", "हाथ से चुनकर माल, तराजू एकदम सीधा — 2019 से भरोसे का वजन सबसे भारी! ⚖️"
                ),
                Map.of(
                        "topic", "एग्जॉटिक स्टॉक",
                        "others", "“ड्रैगन फ्रूट? ये क्या किसी पिक्चर का नाम है भाई?” 🦖",
                        "ours", "ड्रैगन फ्रूट, कीवी, एवोकाडो, ब्लूबेरी — देवरिया में ही फुल VIP प्लेट! 🐉"
                ),
                Map.of(
                        "topic", "मासिक बंदी & टाइमिंग",
                        "others", "“आज मंगल है बंद है, कल मूड नहीं है, परसों धूप ज़्यादा है...” 😴",
                        "ours", "सीधा नियम: सिर्फ़ हर महीने की 15 और 30/31 को मासिक बंदी — बाक़ी हर दिन थोक सप्लाई फुल चालू! 🔥"
                ),
                Map.of(
                        "topic", "शादी-पार्टी थोक",
                        "others", "डिलीवरी के नाम पर मेहमानों के आने के बाद फोन स्विच ऑफ 📵",
                        "ours", "UP व बिहार के 19 शहरों में टाइम पर पेटी पहुँचाते हैं — वरमाला से पहले फ्रूट काउंटर सेट! 🚚"
                )
        );
    }

    public List<FruitItem> getFruits() {
        return List.of(
                // Regular & Daily Favorites
                FruitItem.builder()
                        .id("seb")
                        .nameHindi("कश्मीरी / शिमला / CA सेब")
                        .nameEnglish("Fresh & CA Apples")
                        .emoji("🍎")
                        .category("regular")
                        .categoryLabel("रोज़ के ताज़े फल")
                        .season("all-season")
                        .unitDefault("kg")
                        .badge("सबसे डिमांड में")
                        .badgeColor("rose")
                        .tagline("डॉक्टर को दूर रखना है? तो आईफोन नहीं, रोज़ असली क्रिस्प सेब खाओ भाई!")
                        .pickTip("टाइट, भारी और प्राकृतिक खुशबू वाला सेब ही सबसे मीठा और ज्यूसी होता है।")
                        .featured(true)
                        .build(),
                FruitItem.builder()
                        .id("kela")
                        .nameHindi("ताज़ा केला")
                        .nameEnglish("Ripe Banana")
                        .emoji("🍌")
                        .category("regular")
                        .categoryLabel("रोज़ के ताज़े फल")
                        .season("all-season")
                        .unitDefault("दर्जन")
                        .badge("रोज़ का हीरो")
                        .badgeColor("amber")
                        .tagline("जिम ब्रो का प्रोटीन शेक हो या दादी की पूजा की थाली — केले का जलवा अमर है!")
                        .pickTip("बिना केमिकल के पके केले में डंठल मजबूत और स्वाद नेचुरल मिठास से भरपूर रहता है।")
                        .featured(true)
                        .build(),
                FruitItem.builder()
                        .id("anar")
                        .nameHindi("रसीला अनार")
                        .nameEnglish("Pomegranate (Bhagwa)")
                        .emoji("🔴")
                        .category("regular")
                        .categoryLabel("रोज़ के ताज़े फल")
                        .season("all-season")
                        .unitDefault("kg")
                        .badge("खून बढ़ाओ स्पेशल")
                        .badgeColor("rose")
                        .tagline("छीलने में थोड़ा पेशेंस लगता है — बिल्कुल अपनी क्रश के रिप्लाई जैसा, पर मज़ा डबल!")
                        .pickTip("हल्का चौकोर और वजनदार अनार चुनें — अंदर दाने ठुँसे हुए और लाल निकलते हैं।")
                        .featured(true)
                        .build(),
                FruitItem.builder()
                        .id("angoor")
                        .nameHindi("हरा / काला अंगूर")
                        .nameEnglish("Seedless Grapes")
                        .emoji("🍇")
                        .category("regular")
                        .categoryLabel("रोज़ के ताज़े फल")
                        .season("winter")
                        .unitDefault("kg")
                        .badge("खट्टा-मीठा किक")
                        .badgeColor("purple")
                        .tagline("Netflix से ज़्यादा addictive — एक गुच्छा लिया तो कब साफ होगा पता नहीं चलेगा!")
                        .pickTip("हरे गुच्छे की डंडी ताज़ी हरी हो और दाने टाइट हों — बस वही नंबर-1 माल है।")
                        .featured(false)
                        .build(),
                FruitItem.builder()
                        .id("papita")
                        .nameHindi("पका पपीता")
                        .nameEnglish("Sweet Papaya")
                        .emoji("🥭")
                        .category("regular")
                        .categoryLabel("रोज़ के ताज़े फल")
                        .season("all-season")
                        .unitDefault("पीस")
                        .badge("पेट का बेस्ट फ्रेंड")
                        .badgeColor("amber")
                        .tagline("कल दोस्त की शादी में 8 पूड़ी दबा ली? आज सुबह पपीता हमारी दुकान से ले जाना!")
                        .pickTip("हल्का पीला-नारंगी रंग और दबाने पर थोड़ा नरम — यही परफेक्ट पके पपीते की पहचान है।")
                        .featured(false)
                        .build(),
                FruitItem.builder()
                        .id("santra")
                        .nameHindi("संतरा / मौसमी")
                        .nameEnglish("Orange & Mosambi")
                        .emoji("🍊")
                        .category("regular")
                        .categoryLabel("रोज़ के ताज़े फल")
                        .season("winter")
                        .unitDefault("kg")
                        .badge("विटामिन-C बॉम्ब")
                        .badgeColor("amber")
                        .tagline("इतना ताज़ा रस कि गिलास में डालो तो आलस भी तुरंत छुट्टी लेकर भाग जाए!")
                        .pickTip("पतले छिलके और वजन में भारी संतरा/मौसमी हमेशा सबसे ज़्यादा रस देती है।")
                        .featured(false)
                        .build(),
                FruitItem.builder()
                        .id("amrood")
                        .nameHindi("देसी / रतलाम अमरूद")
                        .nameEnglish("Fresh & Ratlam Guava")
                        .emoji("🍐")
                        .category("seasonal")
                        .categoryLabel("सीज़नल धमाका")
                        .season("winter")
                        .unitDefault("kg")
                        .badge("नमक-मिर्च मस्ट")
                        .badgeColor("emerald")
                        .tagline("सर्दियों की छत वाली धूप + अमरूद + काला नमक = देवरिया का असली 5-स्टार लग्ज़री!")
                        .pickTip("अंदर से हल्का गुलाबी या सफेद, बाहर से चमकदार — खुशबू खुद रास्ता बता देगी।")
                        .featured(false)
                        .build(),

                // Seasonal Superstars
                FruitItem.builder()
                        .id("aam")
                        .nameHindi("दशहरी / लंगड़ा / अल्फांसो आम")
                        .nameEnglish("King of Mangoes")
                        .emoji("🥭")
                        .category("seasonal")
                        .categoryLabel("सीज़नल धमाका")
                        .season("summer")
                        .unitDefault("kg")
                        .badge("फलों का राजा")
                        .badgeColor("amber")
                        .tagline("आम देखकर डाइट तोड़ना पाप नहीं, हमारे पुरखों का पवित्र संस्कार है!")
                        .pickTip("डंठल के पास हल्की मीठी महक आए तो समझो आम नेचरल तरीके से पका है।")
                        .featured(true)
                        .build(),
                FruitItem.builder()
                        .id("tarbooz")
                        .nameHindi("लाल तरबूज")
                        .nameEnglish("Juicy Watermelon")
                        .emoji("🍉")
                        .category("seasonal")
                        .categoryLabel("सीज़नल धमाका")
                        .season("summer")
                        .unitDefault("पीस")
                        .badge("गर्मी कूलर")
                        .badgeColor("rose")
                        .tagline("जून की धूप में बिजली बिल बढ़ाने से अच्छा है — एक ठंडा लाल तरबूज फोड़ दो!")
                        .pickTip("नीचे पीला धब्बा और ठोकने पर गहरी 'धप-धप' आवाज़ मतलब अंदर से एकदम लाल मीठा!")
                        .featured(true)
                        .build(),
                FruitItem.builder()
                        .id("kharbooza")
                        .nameHindi("मीठा खरबूजा")
                        .nameEnglish("Muskmelon")
                        .emoji("🍈")
                        .category("seasonal")
                        .categoryLabel("सीज़नल धमाका")
                        .season("summer")
                        .unitDefault("पीस")
                        .badge("खुशबूदार फ्रेश")
                        .badgeColor("amber")
                        .tagline("जिसकी खुशबू पूरी गली के पड़ोसियों को जलाने के लिए काफी है!")
                        .pickTip("जालीदार छिलका और तेज़ मीठी सुगंध — ऐसा खरबूजा कभी निराश नहीं करता।")
                        .featured(false)
                        .build(),
                FruitItem.builder()
                        .id("litchi")
                        .nameHindi("शाही लीची")
                        .nameEnglish("Muzaffarpur Litchi")
                        .emoji("🍒")
                        .category("seasonal")
                        .categoryLabel("सीज़नल धमाका")
                        .season("summer")
                        .unitDefault("kg")
                        .badge("लिमिटेड सीज़न")
                        .badgeColor("rose")
                        .tagline("ये एक्स की तरह नहीं, साल में एक ही बार आती है — मिस किया तो सीधा अगले साल रोना!")
                        .pickTip("ताज़ा गुलाबी-लाल छिलका और छोटी गुठली वाली शाही लीची सबसे मीठी होती है।")
                        .featured(false)
                        .build(),
                FruitItem.builder()
                        .id("jamun")
                        .nameHindi("काला जामुन")
                        .nameEnglish("Fresh Jamun")
                        .emoji("🫐")
                        .category("seasonal")
                        .categoryLabel("सीज़नल धमाका")
                        .season("monsoon")
                        .unitDefault("kg")
                        .badge("बारिश स्पेशल")
                        .badgeColor("purple")
                        .tagline("जीभ नीली और शर्ट पे दाग न लगे, तो तुम्हारा मानसून फर्जी घोषित हो जाएगा!")
                        .pickTip("चमकदार गहरा बैंगनी-काला और गूदेदार जामुन एकदम मीठा-कसैला टेस्ट देता है।")
                        .featured(false)
                        .build(),
                FruitItem.builder()
                        .id("sharifa")
                        .nameHindi("शरीफा / सीताफल")
                        .nameEnglish("Custard Apple")
                        .emoji("🍈")
                        .category("seasonal")
                        .categoryLabel("सीज़नल धमाका")
                        .season("winter")
                        .unitDefault("kg")
                        .badge("क्रीमी मिठास")
                        .badgeColor("emerald")
                        .tagline("नेचरल आइसक्रीम है भाई — बिना बिजली, बिना प्रिजर्वेटिव, सीधा स्वर्ग से!")
                        .pickTip("जिसकी आंखों के बीच हल्का गैप और पीलापन दिखे, वही मक्खन जैसा मीठा निकलेगा।")
                        .featured(false)
                        .build(),

                // Imported & Exotic
                FruitItem.builder()
                        .id("dragon-fruit")
                        .nameHindi("ड्रैगन फ्रूट")
                        .nameEnglish("Dragon Fruit (Red / White)")
                        .emoji("🐉")
                        .category("exotic")
                        .categoryLabel("इंपोर्टेड & एग्जॉटिक")
                        .season("imported")
                        .unitDefault("पीस")
                        .badge("VIP एग्जॉटिक")
                        .badgeColor("rose")
                        .tagline("प्लेट में रख के स्टोरी डालो — आधी रिलेटिव टीम पूछेगी 'बाबू अमेरिका से लाए हो?'")
                        .pickTip("गहरा गुलाबी छिलका और हल्के लचीले कांटे — ताज़ा और इम्यूनिटी के लिए सुपरफूड।")
                        .featured(true)
                        .build(),
                FruitItem.builder()
                        .id("kiwi")
                        .nameHindi("इंपोर्टेड कीवी")
                        .nameEnglish("Fresh Green Kiwi")
                        .emoji("🥝")
                        .category("exotic")
                        .categoryLabel("इंपोर्टेड & एग्जॉटिक")
                        .season("imported")
                        .unitDefault("बॉक्स")
                        .badge("इम्यूनिटी बूस्टर")
                        .badgeColor("emerald")
                        .tagline("साइज छोटा, परफॉर्मेंस फुल बाहुबली! प्लेटलेट्स हों या मूड — सब अपग्रेड।")
                        .pickTip("ज्यादा सख्त नहीं, हल्का दबने वाला कीवी खट्टा-मीठा बैलेंस परफेक्ट देता है।")
                        .featured(true)
                        .build(),
                FruitItem.builder()
                        .id("avocado")
                        .nameHindi("एवोकाडो")
                        .nameEnglish("Imported Avocado")
                        .emoji("🥑")
                        .category("exotic")
                        .categoryLabel("इंपोर्टेड & एग्जॉटिक")
                        .season("imported")
                        .unitDefault("पीस")
                        .badge("हेल्थ फ्लेक्स")
                        .badgeColor("emerald")
                        .tagline("बेंगलुरु वालों का घमंड खत्म — अब बरहज रोड से टोस्ट पे एवोकाडो चढ़ेगा!")
                        .pickTip("हल्का गहरा रंग और नरम टच — परफेक्ट बटरी टेक्सचर के लिए।")
                        .featured(false)
                        .build(),
                FruitItem.builder()
                        .id("blueberry")
                        .nameHindi("ब्लूबेरी")
                        .nameEnglish("Imported Blueberries")
                        .emoji("🫐")
                        .category("exotic")
                        .categoryLabel("इंपोर्टेड & एग्जॉटिक")
                        .season("imported")
                        .unitDefault("बॉक्स")
                        .badge("सुपरफूड पैक")
                        .badgeColor("sky")
                        .tagline("जेब में छोटा पैक, फायदे इतने कि डाइटीशियन खुद सैल्यूट मारे!")
                        .pickTip("टाइट, सूखे और हल्की सफेदी (ब्लूम) वाले दाने सबसे फ्रेश होते हैं।")
                        .featured(false)
                        .build(),
                FruitItem.builder()
                        .id("strawberry")
                        .nameHindi("स्ट्रॉबेरी")
                        .nameEnglish("Fresh Strawberry")
                        .emoji("🍓")
                        .category("exotic")
                        .categoryLabel("इंपोर्टेड & एग्जॉटिक")
                        .season("winter")
                        .unitDefault("बॉक्स")
                        .badge("फोटो+स्वाद दोनों")
                        .badgeColor("rose")
                        .tagline("शेक बनाओ, केक सजाओ या डेट पे ले जाओ — हर जगह 100/100 नंबर!")
                        .pickTip("पूरी लाल, हरी टोपी ताज़ी और खुशबूदार स्ट्रॉबेरी ही चुनें।")
                        .featured(false)
                        .build(),

                // Specialty / Baskets / Bulk / Hampers / Dry Fruits / Cut Fruits
                FruitItem.builder()
                        .id("fruit-basket")
                        .nameHindi("प्रीमियम फ्रूट बास्केट")
                        .nameEnglish("Gift Fruit Basket")
                        .emoji("🧺")
                        .category("specialty")
                        .categoryLabel("स्पेशल & बल्क पैक")
                        .season("all-season")
                        .unitDefault("बास्केट")
                        .badge("गिफ्ट के लिए बेस्ट")
                        .badgeColor("amber")
                        .tagline("वही पुरानी सोनपापड़ी घुमाते-घुमाते थक गए? सेहत वाली शाही बास्केट दो!")
                        .pickTip("कस्टम बजट और पसंद के फलों के साथ — WhatsApp पर ऑर्डर कन्फर्म करें।")
                        .featured(true)
                        .build(),
                FruitItem.builder()
                        .id("shaadi-bulk")
                        .nameHindi("शादी-त्यौहार बल्क पैक / पेटी")
                        .nameEnglish("Wedding & Bulk Crates")
                        .emoji("📦")
                        .category("specialty")
                        .categoryLabel("स्पेशल & बल्क पैक")
                        .season("all-season")
                        .unitDefault("पेटी")
                        .badge("थोक स्पेशल")
                        .badgeColor("emerald")
                        .tagline("शादी, तिलक, भंडारा या अपनी दुकान — एक कॉल मारो, पूरी गाड़ी लोड तैयार!")
                        .pickTip("बेस्ट थोक रेट और टाइमली डिस्पैच के लिए सीधा WhatsApp या कॉल करें।")
                        .featured(false)
                        .build(),
                FruitItem.builder()
                        .id("gift-hamper")
                        .nameHindi("एग्जॉटिक गिफ्ट हैम्पर")
                        .nameEnglish("Curated Gift Hampers")
                        .emoji("🎁")
                        .category("specialty")
                        .categoryLabel("स्पेशल & बल्क पैक")
                        .season("all-season")
                        .unitDefault("हैम्पर")
                        .badge("ऑर्डर पर उपलब्ध")
                        .badgeColor("purple")
                        .tagline("ससुराल जाओ या बॉस के घर — ऐसा हैम्पर रखोगे तो इज़्ज़त दोगुनी पक्की!")
                        .pickTip("उपलब्धता और कस्टम पैकिंग के लिए WhatsApp पर मैसेज करें।")
                        .featured(false)
                        .build(),
                FruitItem.builder()
                        .id("dry-fruits")
                        .nameHindi("ड्राई फ्रूट्स & कट फ्रूट पैक")
                        .nameEnglish("Dry Fruits & Cut Fruit Boxes")
                        .emoji("🥜")
                        .category("specialty")
                        .categoryLabel("स्पेशल & बल्क पैक")
                        .season("all-season")
                        .unitDefault("पैक")
                        .badge("पूछताछ पर उपलब्ध")
                        .badgeColor("sky")
                        .tagline("ऑफिस में समोसे खाकर सो रहे हो? ड्राई फ्रूट्स & कट पैक मंगाकर स्मार्ट बनो!")
                        .pickTip("ताज़ा स्टॉक और उपलब्धता जानने के लिए WhatsApp पर पिंग करें।")
                        .featured(false)
                        .build()
        );
    }

    public List<SeasonGuide> getSeasonGuides() {
        return List.of(
                SeasonGuide.builder()
                        .id("summer")
                        .label("गर्मी")
                        .months("मार्च – जून")
                        .emoji("☀️")
                        .heading("लू भगाओ, रसीले फलों से दोस्ती बढ़ाओ!")
                        .funnyLine("जब सूरज चाचा फुल पावर पर हों, तो कोल्ड ड्रिंक नहीं — आम, तरबूज और लीची उठाओ!")
                        .accentColor("amber")
                        .bestFruits(List.of("दशहरी / लंगड़ा / अल्फांसो आम", "लाल तरबूज", "मीठा खरबूजा", "शाही लीची", "नारियल / खीरा कॉम्बो"))
                        .freshnessTips(List.of(
                                "आम को कभी बर्फ के नीचे दबाकर मत खरीदो — असली नेचुरल पका आम खुद खुशबू देगा।",
                                "तरबूज के नीचे हल्का पीला निशान मतलब वो खेत में धूप खाकर पूरा पका है।",
                                "लीची हमेशा लाल छिलके और ताज़ी हरी टहनी देखकर लो।"
                        ))
                        .build(),
                SeasonGuide.builder()
                        .id("monsoon")
                        .label("बरसात")
                        .months("जुलाई – सितंबर")
                        .emoji("🌧️")
                        .heading("पकोड़े बढ़िया हैं, पर इम्यूनिटी का भी खयाल रखो!")
                        .funnyLine("बारिश में चाय-पकोड़ा तो चलेगा, पर साथ में जामुन और अनार नहीं खाया तो मज़ा अधूरा!")
                        .accentColor("sky")
                        .bestFruits(List.of("काला जामुन", "नाशपाती", "आलूबुखारा", "ताज़ा अनार", "केला & पपीता"))
                        .freshnessTips(List.of(
                                "बारिश के मौसम में कटे हुए फल खुले में मत रखो — ताज़ा साबुत फल लाओ और घर में धोकर खाओ।",
                                "अंदर से मीठी नाशपाती हल्की भारी और बिना काले दाग के होती है।",
                                "जामुन को नमक के साथ तुरंत खाओ, ज़्यादा दिन स्टोर मत करो।"
                        ))
                        .build(),
                SeasonGuide.builder()
                        .id("winter")
                        .label("सर्दी")
                        .months("अक्टूबर – फरवरी")
                        .emoji("❄️")
                        .heading("रज़ाई में सेहत वाला स्वैग!")
                        .funnyLine("ठंड में विटामिन-C और लाल-लाल स्ट्रॉबेरी — स्किन भी ग्लो करेगी और जुकाम भी दूर भागेगा!")
                        .accentColor("emerald")
                        .bestFruits(List.of("कश्मीरी / CA सेब", "संतरा & मौसमी", "देसी / रतलाम अमरूद", "काला & हरा अंगूर", "शरीफा (सीताफल)", "स्ट्रॉबेरी"))
                        .freshnessTips(List.of(
                                "संतरा/मौसमी जितना भारी होगा, जूस उतना ही ज़्यादा निकलेगा — हल्के फलों से बचो।",
                                "सर्दियों में मीठे अमरूद की पहचान है हल्की पीली-हरी चमक और तीखी खुशबू।",
                                "अंगूर हमेशा डंडी के पास से चेक करो — सूखी भूरी डंडी मतलब माल पुराना।"
                        ))
                        .build(),
                SeasonGuide.builder()
                        .id("all-season")
                        .label("बारहमासी")
                        .months("पूरे 12 महीने")
                        .emoji("🌿")
                        .heading("पूरे 12 महीने — पक्की थोक सप्लाई, फुल फ्रेशनेस!")
                        .funnyLine("चाहे जनवरी हो या जून, RK Fruit and Company & Jaiswal Fruit and Company पे ये ऑल-राउंडर हमेशा तैयार मिलते हैं। (मासिक बंदी: 15 व 30/31)")
                        .accentColor("emerald")
                        .bestFruits(List.of("कश्मीरी / शिमला / CA सेब", "ताज़ा केला", "रसीला भगवा अनार", "पका पपीता", "चीकू & अनानास"))
                        .freshnessTips(List.of(
                                "केले हमेशा ताज़ी डंठल वाले लें — घर पे आराम से 3-4 दिन चलते हैं।",
                                "अनार चुनते वक्त चमक नहीं, वजन और हल्का चौकोर आकार देखो।",
                                "फ्रेशनेस पर ज़रा भी शक हो तो हम खुद दूसरा पीस बदलकर देते हैं!"
                        ))
                        .build(),
                SeasonGuide.builder()
                        .id("exotic")
                        .label("एग्जॉटिक / VIP")
                        .months("ऑन-डिमांड & रेगुलर")
                        .emoji("✨")
                        .heading("देवरिया में इंटरनेशनल फलों का जलवा!")
                        .funnyLine("ड्रैगन फ्रूट से लेकर एवोकाडो तक — अब बड़े शहर वाली प्लेट सीधे बरहज रोड से!")
                        .accentColor("purple")
                        .bestFruits(List.of("रेड & व्हाइट ड्रैगन फ्रूट", "इंपोर्टेड कीवी", "बटरी एवोकाडो", "ब्लूबेरी पैक", "इंपोर्टेड सेब & नाशपाती"))
                        .freshnessTips(List.of(
                                "एवोकाडो तुरंत खाना हो तो हल्का नरम लो, 2 दिन बाद खाना हो तो थोड़ा टाइट लो।",
                                "ब्लूबेरी धोने से पहले फ्रिज में सूखी ही रखो — जल्दी खराब नहीं होती।",
                                "एग्जॉटिक माल की ताज़गी और उपलब्धता के लिए पहले WhatsApp कर दो!"
                        ))
                        .build()
        );
    }

    public List<DeliveryArea> getDeliveryAreas() {
        return List.of(
                DeliveryArea.builder()
                        .name("Deoria")
                        .hindiName("देवरिया")
                        .districtNote("होम बेस • बरहज रोड, ITI के पास")
                        .badge("सबसे तेज़")
                        .funnyLine("अरे भाई, देवरिया तो अपना घर है — यहाँ ताज़गी सबसे पहले और पूरे स्वैग से पहुँचती है!")
                        .build(),
                DeliveryArea.builder()
                        .name("Kasia (Kushinagar)")
                        .hindiName("कसया (कुशीनगर)")
                        .districtNote("थोक सप्लाई • दुकान & बल्क")
                        .badge("डिलीवरी चालू")
                        .funnyLine("कसया तक फ्रेश माल बिना थके पहुँचता है — बस WhatsApp पे लिस्ट फेंको।")
                        .build(),
                DeliveryArea.builder()
                        .name("Padrauna")
                        .hindiName("पडरौना")
                        .districtNote("थोक सप्लाई • दुकान & बल्क")
                        .badge("डिलीवरी चालू")
                        .funnyLine("पडरौना की शादियों में भी अब देवरिया वाली प्रीमियम फ्रेशनेस की चर्चा है!")
                        .build(),
                DeliveryArea.builder()
                        .name("Gorakhpur")
                        .hindiName("गोरखपुर")
                        .districtNote("थोक, बल्क & एग्जॉटिक")
                        .badge("पॉपुलर रूट")
                        .funnyLine("गोरखपुर वालों, मॉल में दोगुना पैसा क्यों फूँकना जब असली ताज़गी यहाँ तैयार है?")
                        .build(),
                DeliveryArea.builder()
                        .name("Azamgarh")
                        .hindiName("आजमगढ़")
                        .districtNote("थोक & स्पेशल ऑर्डर")
                        .badge("डिलीवरी चालू")
                        .funnyLine("आजमगढ़ तक भी अपना विश्वास और ताज़ी पेटियाँ समय से पहले दस्तक देती हैं!")
                        .build(),
                DeliveryArea.builder()
                        .name("Dohrighat")
                        .hindiName("दोहरीघाट")
                        .districtNote("थोक सप्लाई • दुकान & बल्क")
                        .badge("डिलीवरी चालू")
                        .funnyLine("नदी पार हो या इस पार — दोहरीघाट में भी ताज़गी एकदम दमदार!")
                        .build(),
                DeliveryArea.builder()
                        .name("Barhalganj")
                        .hindiName("बड़हलगंज")
                        .districtNote("गोरखपुर रूट • थोक सप्लाई")
                        .badge("डिलीवरी चालू")
                        .funnyLine("बड़हलगंज की मंडी और शादियों में अब देवरिया से सीधा ताज़ा माल!")
                        .build(),
                DeliveryArea.builder()
                        .name("Salempur")
                        .hindiName("सलेमपुर")
                        .districtNote("देवरिया • थोक सप्लाई")
                        .badge("तेज़ रूट")
                        .funnyLine("सलेमपुर वालों को तो बस एक कॉल मारना है — गाड़ी तैयार मिलती है!")
                        .build(),
                DeliveryArea.builder()
                        .name("Barhaj")
                        .hindiName("बरहज")
                        .districtNote("देवरिया • बरहज रोड सीधा लिंक")
                        .badge("तेज़ रूट")
                        .funnyLine("अपना तो रोड ही बरहज रोड है भाई — यहाँ डिलीवरी रॉकेट से तेज़!")
                        .build(),
                DeliveryArea.builder()
                        .name("Rudrapur")
                        .hindiName("रुद्रपुर")
                        .districtNote("देवरिया • थोक सप्लाई")
                        .badge("तेज़ रूट")
                        .funnyLine("रुद्रपुर के हर दुकानदार और आयोजन के लिए ताज़ी पेटियाँ हमेशा तैयार!")
                        .build(),
                DeliveryArea.builder()
                        .name("Gauri Bazar")
                        .hindiName("गौरी बाजार")
                        .districtNote("देवरिया • थोक सप्लाई")
                        .badge("तेज़ रूट")
                        .funnyLine("गौरी बाजार में भी अब प्रीमियम सेब, आम और एग्जॉटिक का सीधा सप्लाई!")
                        .build(),
                DeliveryArea.builder()
                        .name("Chauri Chaura")
                        .hindiName("चौरी चौरा")
                        .districtNote("गोरखपुर रूट • थोक सप्लाई")
                        .badge("डिलीवरी चालू")
                        .funnyLine("चौरी चौरा के व्यापारियों का भरोसा — ताज़ा माल, सीधा भाव!")
                        .build(),
                DeliveryArea.builder()
                        .name("Tamkuhi Raj")
                        .hindiName("तमकुही राज")
                        .districtNote("कुशीनगर • थोक सप्लाई")
                        .badge("डिलीवरी चालू")
                        .funnyLine("तमकुही तक टाइम पर डिस्पैच — गुणवत्ता से ज़रा भी समझौता नहीं!")
                        .build(),
                DeliveryArea.builder()
                        .name("Fazilnagar")
                        .hindiName("फाजिलनगर")
                        .districtNote("कुशीनगर • थोक सप्लाई")
                        .badge("डिलीवरी चालू")
                        .funnyLine("फाजिलनगर मंडी के लिए रोज़ाना भरोसेमंद थोक फल सप्लाई!")
                        .build(),
                DeliveryArea.builder()
                        .name("Siwan (Bihar)")
                        .hindiName("सीवान (बिहार)")
                        .districtNote("बिहार रूट • थोक & बल्क")
                        .badge("बिहार स्पेशल")
                        .funnyLine("UP हो या बिहार — सीवान में भी अब हमारी ताज़ी पेटियों का ही राज़ है!")
                        .build(),
                DeliveryArea.builder()
                        .name("Mairwa (Bihar)")
                        .hindiName("मैरवा (बिहार)")
                        .districtNote("सीवान बॉर्डर • थोक सप्लाई")
                        .badge("तेज़ बिहार रूट")
                        .funnyLine("बॉर्डर के उस पार मैरवा तक भी बिना रुके पहुँचता है ताज़ा स्टॉक!")
                        .build(),
                DeliveryArea.builder()
                        .name("Chhapra (Bihar)")
                        .hindiName("छपरा (बिहार)")
                        .districtNote("सारण, बिहार • थोक & बल्क")
                        .badge("बिहार स्पेशल")
                        .funnyLine("छपरा तक सीधी थोक सप्लाई — पेटी खुलते ही क्वालिटी खुद बोलेगी!")
                        .build(),
                DeliveryArea.builder()
                        .name("Gopalganj (Bihar)")
                        .hindiName("गोपालगंज (बिहार)")
                        .districtNote("बिहार रूट • थोक & बल्क")
                        .badge("बिहार स्पेशल")
                        .funnyLine("गोपालगंज के व्यापारियों के लिए बेस्ट थोक रेट और पक्का माल!")
                        .build(),
                DeliveryArea.builder()
                        .name("Malmaliya (Bihar)")
                        .hindiName("मलमलिया (बिहार)")
                        .districtNote("सीवान, बिहार • थोक सप्लाई")
                        .badge("बिहार स्पेशल")
                        .funnyLine("मलमलिया तक टाइमली डिस्पैच — बस WhatsApp पर लिस्ट भेजें!")
                        .build()
        );
    }

    public List<GuaranteePillar> getGuaranteePillars() {
        return List.of(
                GuaranteePillar.builder()
                        .title("100% हैंड-पिक्ड फ्रेशनेस")
                        .subtitle("आँख बंद करके मत लो — हम खुद चुनकर देते हैं")
                        .icon("sparkles")
                        .badge("RK की शपथ")
                        .description("हर सेब, आम और ड्रैगन फ्रूट हमारे हाथ से पास होकर निकलता है। गला-दबा माल? अपने यहाँ नो एंट्री!")
                        .build(),
                GuaranteePillar.builder()
                        .title("सही वजन, साफ़ नीयत")
                        .subtitle("तराजू में चालाकी नहीं, 2019 से भरोसे का खेल")
                        .icon("scale")
                        .badge("जीरो झोल")
                        .description("सिर्फ़ थोक विक्रेता — जो पेटी और वजन बोला गया है वही मिलेगा। न ऊपर-नीचे का खेल, न छिपा हुआ चार्ज।")
                        .build(),
                GuaranteePillar.builder()
                        .title("नेचुरल पकावट & सेफ स्टॉक")
                        .subtitle("परिवार और बच्चों की सेहत से कोई कॉम्प्रोमाइज नहीं")
                        .icon("shield-check")
                        .badge("वैक्स-बैन")
                        .description("ताज़े सीज़नल फल सीधे मंडी और भरोसेमंद सप्लायर से — ताकि स्वाद भी असली हो और सेहत भी।")
                        .build(),
                GuaranteePillar.builder()
                        .title("लाइव रेट, सीधा हिसाब")
                        .subtitle("आज का ताज़ा रेट कॉल/WhatsApp पर कन्फर्म करो")
                        .icon("message-circle")
                        .badge("फुल ट्रांसपेरेंसी")
                        .description("मंडी का भाव रोज़ बदलता है — इसलिए पुराना रेट नहीं चिपकाते। कॉल करो और आज का बेस्ट रेट लो!")
                        .build()
        );
    }

    public List<OwnerProfile> getOwners() {
        return List.of(
                OwnerProfile.builder()
                        .id("ashok")
                        .name("Ashok Jaiswal Ji")
                        .role("को-फाउंडर & थोक / मंडी पिलर")
                        .badge("EXPERIENCE & TRUST")
                        .initials("AJ")
                        .photoPath("/images/ashok.jpg")
                        .bio("RK Fruit and Company & Jaiswal Fruit and Company की असली नींव — अशोक जी मंडी से सीधी खरीद, क्वालिटी ग्रेडिंग, थोक सप्लाई और भरोसेमंद व्यापारी नेटवर्क को संभालते हैं। पेटी खुलने से पहले ही बता देते हैं कि कौन-सा माल राजा है और कौन-सा बस दिखावा!")
                        .savageQuote("“फल की चमक देखकर मत ठगाओ — वजन, खुशबू और भरोसा देखकर खरीदो। 2019 से यही हमारी पहचान है।”")
                        .specialty("होलसेल / थोक सप्लाई, मंडी सोर्सिंग, क्वालिटी ग्रेडिंग")
                        .phone("6386643860")
                        .whatsapp("916386643860")
                        .instagram("https://www.instagram.com/rahuljaiswal3203?dmpr=emp1YXcwczY1ZjAy")
                        .gradientClass("from-amber-600 via-orange-500 to-emerald-600")
                        .strengths(List.of(
                                "मंडी से सीधा ताज़ा माल सोर्सिंग",
                                "शादी, त्यौहार और दुकानदारों के लिए थोक पेटियाँ",
                                "कड़क क्वालिटी चेक — बिना दाग-धब्बे का स्टॉक",
                                "पक्का हिसाब, समय पर डिस्पैच और लंबा रिश्ता"
                        ))
                        .build(),
                OwnerProfile.builder()
                        .id("rahul")
                        .name("Rahul Jaiswal Ji")
                        .role("को-फाउंडर & फ्रंटलाइन बॉस")
                        .badge("EST. 2019 • DEORIA")
                        .initials("RJ")
                        .photoPath("/images/rahul.jpg")
                        .bio("2019 से देवरिया में ताज़े फलों की थोक सप्लाई का नया स्टैंडर्ड सेट करने वाले राहुल जी — खुद व्यापारी डीलिंग, WhatsApp ऑर्डर, एग्जॉटिक स्टॉक और डिलीवरी कोऑर्डिनेशन की कमान संभालते हैं। इनका सीधा रूल है: 'ग्राहक खुश होकर दोबारा आए, तभी असली कमाई है!'")
                        .savageQuote("“एक बार हमारे यहाँ का फल चख लो भाई, फिर बाकी दुकान पे सिर्फ मोल-भाव करने जाओगे — खरीदने तो यहीं आओगे!”")
                        .specialty("थोक व्यापारी रिलेशन्स, एग्जॉटिक फ्रूट्स, WhatsApp & बल्क ऑर्डर")
                        .phone("6386643860")
                        .whatsapp("916386643860")
                        .instagram("https://www.instagram.com/rahuljaiswal3203?dmpr=emp1YXcwczY1ZjAy")
                        .gradientClass("from-emerald-600 via-teal-600 to-amber-500")
                        .strengths(List.of(
                                "थोक & इंस्टेंट WhatsApp ऑर्डर मैनेजमेंट",
                                "इंपोर्टेड & एग्जॉटिक फलों की खास सोर्सिंग",
                                "UP व बिहार के 19 शहरों में डिलीवरी और ग्राहक संतुष्टि",
                                "शादी-पार्टी और गिफ्ट बास्केट कस्टमाइज़ेशन"
                        ))
                        .build()
        );
    }

    public List<String> getFalGyanQuotes() {
        return List.of(
                "आम देखकर डाइट तोड़ना पाप नहीं, हमारे देवरिया का पवित्र संस्कार है! 🥭",
                "मॉल में 400 रुपये का 2 सेब खरीद के अमीर मत फील करो — असली दिमागदार लोग बरहज रोड आते हैं! 🍎",
                "रिश्ते और फल दोनों तभी टिकते हैं जब अंदर से मीठे हों — बाहर की वैक्स चमक से सब कटते हैं! 🔪",
                "सोनपापड़ी का डिब्बा 17 घरों में घूम चुका है भाई — इस बार किसी को प्रीमियम फ्रूट बास्केट देकर शॉक कर दो! 🧺",
                "बहाना मत मारो कि 'जिम सोमवार से' — पहले आज एक किलो अनार और सेब तो घर ले जाओ! 🔴",
                "कीवी दिखती छोटी है, पर इम्यूनिटी बढ़ाने में पूरा मोहल्ला गोद ले लेती है! 🥝",
                "पुराना रेट वेबसाइट पे चिपकाकर ग्राहक को घुमाने से अच्छा है — एक कॉल करो और आज का लाइव भाव लो! 📞",
                "ड्रैगन फ्रूट सिर्फ नाम से खतरनाक है — तेरे उस गुस्सैल रिश्तेदार से सौ गुना ज़्यादा स्वीट! 🐉",
                "जो दोस्त हर बार खाली हाथ घर आता है, उसे ये लिंक भेज दो — अगली बार कम से कम केला तो लाए! 🍌",
                "शादी में 56 भोग रख दो, पर फूफा जी की पैनी नज़र सबसे पहले ताज़ी फ्रूट प्लेट पे ही रुकती है! 🍇",
                "सच्चा प्यार और असली पका खरबूजा — दोनों की खुशबू छुपाए नहीं छुपती! 🍈",
                "एवोकाडो खाने के लिए अब बेंगलुरु वाली टिकट मत कटाओ — बरहज रोड, ITI के पास आओ! 🥑",
                "2019 से एक ही उसूल: तराजू सीधा, माल ताज़ा और ग्राहक की स्माइल 100% गारंटी! ⚖️",
                "ज़िंदगी में कुछ लोग कच्चे पपीते जैसे होते हैं — समय से पहले पकने का नाटक करते हैं! 🤡",
                "कोल्ड ड्रिंक से सिर्फ़ गैस और पश्चाताप मिलता है — एक ठंडा लाल तरबूज खाओ, आत्मा तृप्त हो जाएगी! 🍉",
                "ताज़ा फल और अच्छी सुबह — दिन अच्छा करने के लिए बस यही दो चीज़ें काफी हैं! 🍎"
        );
    }
}
