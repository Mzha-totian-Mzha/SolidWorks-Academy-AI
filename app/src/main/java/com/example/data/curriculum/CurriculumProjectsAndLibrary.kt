package com.example.data.curriculum

import com.example.data.model.CadModelType
import com.example.data.model.EngineeringTable
import com.example.data.model.GlossaryTerm
import com.example.data.model.PracticalProject

object CurriculumProjectsAndLibrary {

    val projects: List<PracticalProject> = listOf(
        PracticalProject(
            id = "proj_hex_bolt",
            titleFa = "پیچ و مهره استاندارد M12",
            titleEn = "ISO 4014 Hex Bolt & Nut (M12x1.75)",
            difficulty = "مبتدی",
            estimatedMinutes = 25,
            xpReward = 90,
            modelType = CadModelType.HEX_BOLT,
            description = "طراحی پارامتریک پیچ شش‌گوش سرپخ‌دار و مهره منطبق با استاندارد ISO 4014 همراه با رزوه واقعی Helical Sweep و مونتاژ با Screw Mate.",
            toolsUsed = listOf("Polygon Sketch", "Extruded Boss", "Revolved Cut", "Helix and Spiral", "Swept Cut", "Screw Mate"),
            designSteps = listOf(
                "ترسیم شش‌گوش با آچارخور 19mm روی Front Plane و حجم‌دهی با Extruded Boss به ضخامت 7.5mm.",
                "ترسیم کمان پخ 30 درجه در مقطع جانبی و اجرای Revolved Cut برای سر شش‌گوش.",
                "حجم‌دهی ساقه پیچ به قطر 12mm و طول 50mm، سپس ایجاد رزوه مارپیچی با Helix and Spiral (گام 1.75mm) و پروفیل مثلثی Swept Cut.",
                "طراحی مهره M12 با استفاده از Hole Wizard / Cosmetic Thread یا Helical Cut و مونتاژ دو قطعه با Concentric + Screw Mate."
            ),
            targetFormats = listOf("SLDPRT", "SLDASM", "STEP", "STL"),
            drawingSpecs = listOf("استاندارد رزوه: M12 x 1.75 - 6g", "آچارخور (S): 19 mm", "جنس پیشنهادی: Alloy Steel Class 8.8")
        ),
        PracticalProject(
            id = "proj_spur_gear",
            titleFa = "چرخ‌دنده ساده صنعتی (M2 / Z24)",
            titleEn = "Involute Spur Gear (Module 2, 24 Teeth)",
            difficulty = "متوسط",
            estimatedMinutes = 35,
            xpReward = 110,
            modelType = CadModelType.SPUR_GEAR,
            description = "مدل‌سازی چرخ‌دنده ساده با پروفیل دندانه دقیق، جاخار شفت (Keyway) طبق استاندارد DIN 6885 و توپی مرکزی.",
            toolsUsed = listOf("Equations", "Circle & Pitch Diameter", "Extruded Cut", "Circular Pattern", "Fillet", "Keyway Cut"),
            designSteps = listOf(
                "تعریف متغیرهای ماژول (m=2)، تعداد دندانه (z=24)، قطر گام (d=48mm) و قطر نوک دندانه (da=52mm) در Equations.",
                "حجم‌دهی بدنه دیسک به قطر خارجی 52mm و ضخامت 18mm به صورت Mid Plane.",
                "ترسیم پروفیل یک فضای بین دندانه و برش آن با Extruded Cut، سپس تکرار 24 عددی با Circular Pattern.",
                "ایجاد سوراخ مرکزی Ø20 H7 همراه با جاخار 6mm و پخ لبه‌های چرخ‌دنده."
            ),
            targetFormats = listOf("SLDPRT", "SLDDRW", "STEP", "DXF"),
            drawingSpecs = listOf("مدول (m): 2 mm | تعداد دندانه (z): 24", "قطر گام: Ø48.0 mm | سوراخ شفت: Ø20 H7", "فولاد سمانتاسیون: 16MnCr5")
        ),
        PracticalProject(
            id = "proj_stepped_shaft",
            titleFa = "شفت انتقال قدرت پله‌دار",
            titleEn = "Stepped Transmission Shaft & Keyway",
            difficulty = "متوسط",
            estimatedMinutes = 30,
            xpReward = 100,
            modelType = CadModelType.FLANGED_SHAFT,
            description = "طراحی شفت پله‌دار دوار شامل نشیمنگاه بلبرینگ، شیار خار، شیار خار فنری (Retaining Ring) و نقشه ساخت با تلرانس هندسی.",
            toolsUsed = listOf("Revolved Boss/Base", "Plane Offset", "Slot Sketch", "Extruded Cut", "Chamfer", "Section View"),
            designSteps = listOf(
                "ترسیم نیم‌مقطع پله‌های شفت (قطرهای Ø20, Ø25, Ø32, Ø25, Ø20) حول Centerline افقی و دوران با Revolve.",
                "ایجاد شیار خار (Keyway) با ترسیم Straight Slot روی صفحه مماس بالایی و برش به عمق 3.5mm.",
                "ایجاد شیار رینگ فنری DIN 471 روی دو پله کناری و گرد کردن گلوگاه‌ها برای کاهش تمرکز تنش.",
                "تهیه نقشه ساخت همراه با نمای برش و تلرانس k6 برای نشیمنگاه بلبرینگ."
            ),
            targetFormats = listOf("SLDPRT", "SLDDRW", "PDF", "STEP"),
            drawingSpecs = listOf("تلرانس نشیمنگاه بلبرینگ: Ø25 k6", "هم‌محوری (Concentricity): 0.02 mm نسبت به Datum A-B", "صافی سطح: Ra 0.8 µm"),
            useBlueprintPreview = true
        ),
        PracticalProject(
            id = "proj_flange",
            titleFa = "فلنج جوشی گلودار صنعتی",
            titleEn = "ASME / DIN Weld Neck Flange",
            difficulty = "مبتدی تا متوسط",
            estimatedMinutes = 25,
            xpReward = 95,
            modelType = CadModelType.FLANGED_SHAFT,
            description = "طراحی فلنج اتصال لوله‌کشی فشارقوی با گردن مخروطی، سطح آب‌بندی Raised Face و الگوی دایره‌ای پیچ‌ها.",
            toolsUsed = listOf("Revolved Boss/Base", "Hole Wizard", "Circular Pattern", "Chamfer", "Fillet"),
            designSteps = listOf(
                "ترسیم مقطع فلنج شامل صفحه، سطح برجسته آب‌بندی (2mm) و گلودار مخروطی و دوران با Revolve.",
                "ایجاد سوراخ‌های M14 با Hole Wizard روی قطر گام دایره‌ای (PCD = 145mm).",
                "تکرار 8 سوراخ با Circular Pattern و ایجاد پخ جوش (Weld Bevel) 37.5 درجه در نوک گردنه."
            ),
            targetFormats = listOf("SLDPRT", "SLDDRW", "STEP", "IGES"),
            drawingSpecs = listOf("استاندارد: EN 1092-1 PN16 DN65", "سوراخ‌کاری: 8 x Ø18 mm روی PCD 145", "جنس: ASTM A105 Carbon Steel")
        ),
        PracticalProject(
            id = "proj_ball_bearing",
            titleFa = "بلبرینگ شیارعمیق ۶۲۰۵",
            titleEn = "Deep Groove Ball Bearing 6205 (25x52x15)",
            difficulty = "متوسط",
            estimatedMinutes = 40,
            xpReward = 120,
            modelType = CadModelType.BALL_BEARING,
            description = "مدل‌سازی مجموعه مونتاژی بلبرینگ شامل رینگ داخلی، رینگ خارجی، ساچمه‌های فولادی و قفسه نگه‌دارنده با Exploded View.",
            toolsUsed = listOf("Revolved Boss", "Circular Component Pattern", "Concentric Mate", "Width Mate", "Exploded View"),
            designSteps = listOf(
                "طراحی رینگ داخلی (Ø25 داخلي) و رینگ خارجی (Ø52 بیرونی) با شیار کروی مسیر ساچمه توسط Revolve.",
                "ساخت تک‌ساچمه به قطر 7.938mm با دوران نیم‌دایره.",
                "ساخت قفسه ورق‌کاری یا برنجی در محیط Assembly و مونتاژ ساچمه‌ها در شیار با استفاده از Circular Component Pattern (9 عدد).",
                "ساخت Exploded View با خطوط راهنما و بررسی حرکت چرخشی رینگ‌ها."
            ),
            targetFormats = listOf("SLDPRT", "SLDASM", "SLDDRW", "STEP"),
            drawingSpecs = listOf("کد استاندارد: ISO 6205 (25 x 52 x 15 mm)", "تعداد ساچمه: 9 عدد", "تلرانس نشیمنگاه: d=25 H7 / D=52 J7")
        ),
        PracticalProject(
            id = "proj_industrial_vise",
            titleFa = "گیره رومیزی و صنعتی",
            titleEn = "Industrial Bench Vise Assembly",
            difficulty = "پیشرفته",
            estimatedMinutes = 60,
            xpReward = 150,
            modelType = CadModelType.MACHINED_BLOCK,
            description = "پروژه کامل مونتاژ و تحلیل مکانیکی گیره صنعتی شامل فک ثابت، فک متحرک، پیچ ذوزنقه‌ای، اهرم و پین‌های برشی.",
            toolsUsed = listOf("Extrude", "Rib", "Draft", "Helical Thread", "Limit Distance Mate", "Interference Detection"),
            designSteps = listOf(
                "مدل‌سازی بدنه ریخته‌گری فک ثابت با شیب قالب‌گیری (Draft) و دنده‌های تقویتی (Rib).",
                "طراحی فک متحرک و راهنمای کشویی دقیق، فک‌های آج‌دار قابل تعویض و پیچ قدرت ذوزنقه‌ای.",
                "مونتاژ اجزا و محدود کردن کورس حرکت فک متحرک با Limit Distance Mate (0 تا 110mm).",
                "اجرای Interference Detection و تحلیل تنش روی فک تحت نیروی گیره 5kN."
            ),
            targetFormats = listOf("SLDPRT", "SLDASM", "SLDDRW", "STEP", "PDF"),
            drawingSpecs = listOf("کورس بازشدن فک: 110 mm", "نیروی گیره اسمی: 5,000 N", "جنس بدنه: Ductile Cast Iron GGG40")
        ),
        PracticalProject(
            id = "proj_scissor_jack",
            titleFa = "جک مکانیکی قیچی خودرو",
            titleEn = "Mechanical Scissor Jack Mechanism",
            difficulty = "پیشرفته",
            estimatedMinutes = 55,
            xpReward = 145,
            modelType = CadModelType.MACHINED_BLOCK,
            description = "طراحی بازوهای ورق‌کاری جک قیچی، پین‌های لولایی و پیچ محرک با شبیه‌سازی حرکت بالا و پایین رفتن جک در Motion Study.",
            toolsUsed = listOf("Sheet Metal Base Flange", "Pin/Slot Mate", "Gear/Screw Motion", "Motion Study", "Static Simulation"),
            designSteps = listOf(
                "مدل‌سازی 4 بازوی ورق‌کاری متقارن با قابلیت چرخ‌دنده‌ای در سر بازوها و پین‌های اتصال.",
                "طراحی پایه کف، زین بالایی و بلوک رزوه‌دار میانی.",
                "مونتاژ با قیود Concentric و Coincident و تست حرکت آزاد بازوها قبل از قفل کردن زاویه.",
                "اجرای شبیه‌سازی بارگذاری عمودی 10kN روی زین بالایی و بررسی کمانش یا تمرکز تنش در پین‌ها."
            ),
            targetFormats = listOf("SLDPRT", "SLDASM", "DXF", "STEP"),
            drawingSpecs = listOf("ظرفیت اسمی: 1.5 Ton (15 kN)", "ورق بازو: St52 ضخامت 4 mm", "ضریب اطمینان حداقل: FOS >= 2.2")
        ),
        PracticalProject(
            id = "proj_centrifugal_pump",
            titleFa = "پمپ گریز از مرکز (پروانه و حلزونی)",
            titleEn = "Centrifugal Pump Impeller & Volute Casing",
            difficulty = "مهندسی حرفه‌ای",
            estimatedMinutes = 75,
            xpReward = 180,
            modelType = CadModelType.SPUR_GEAR,
            description = "طراحی سطوح پیچیده پره‌های پروانه پمپ (Impeller) با Sweep/Loft، پوسته حلزونی (Volute) با Variable Fillet و مونتاژ آب‌بندی مکانیکی.",
            toolsUsed = listOf("Surface Loft", "Thicken", "Circular Pattern", "Variable Radius Fillet", "Shell", "Exploded View"),
            designSteps = listOf(
                "مدل‌سازی صفحه پشتی پروانه و طراحی یک پره خمیده با Loft بین منحنی‌های هاب و شراد.",
                "تکرار 6 پره با Circular Pattern و ایجاد توپی مخروطی جریان.",
                "طراحی پوسته حلزونی (Volute) با مقطع متغیر Loft شده در طول مسیر دایره‌ای و پوسته کردن دیواره با Shell.",
                "مونتاژ شفت، بلبرینگ‌ها، پروانه و پوسته به همراه واشر و پیچ‌های فلنج."
            ),
            targetFormats = listOf("SLDPRT", "SLDASM", "STEP", "IGES"),
            drawingSpecs = listOf("تعداد پره: 6 عدد خمیده به عقب", "فلنج ورودی/خروجی: DN50 / DN40", "تست تداخل پره با حلزونی: لقی 1.5 mm")
        ),
        PracticalProject(
            id = "proj_helical_gearbox",
            titleFa = "گیربکس صنعتی تک‌مرحله (مجموعه کامل)",
            titleEn = "Industrial Helical Gearbox Assembly",
            difficulty = "مهندسی حرفه‌ای",
            estimatedMinutes = 90,
            xpReward = 220,
            modelType = CadModelType.SPUR_GEAR,
            description = "پروژه جامع طراحی صنعتی شامل هوزینگ ریخته‌گری دوتکه، جفت چرخ‌دنده هلیکال، شفت‌های ورودی و خروجی، بلبرینگ‌ها، کاسه‌نمد، برش مقطعی مونتاژ و نقشه انفجاری BOM.",
            toolsUsed = listOf("Helix Gear Sweep", "Multi-body Housing", "Sub-Assemblies", "Gear Mate", "Section View", "BOM & Balloons"),
            designSteps = listOf(
                "محاسبه نسبت تبدیل (مثلاً i = 3.2) و فاصله محوری دو شفت در Spreadsheet یا Equations.",
                "طراحی پوسته پایین و درپوش بالایی گیربکس با دنده‌های خنک‌کننده (Cooling Fins) و نشیمنگاه بلبرینگ.",
                "مونتاژ زیرمجموعه‌های شفت ورودی و خروجی، افزودن چرخ‌دنده‌های هلیکال، بلبرینگ‌های 6205 و کاسه‌نمد.",
                "تنظیم Gear Mate، بررسی Interference Detection، تهیه نمای برش A-A و نقشه مونتاژی کامل همراه با جدول BOM."
            ),
            targetFormats = listOf("SLDPRT", "SLDASM", "SLDDRW", "STEP", "PDF"),
            drawingSpecs = listOf("نسبت تبدیل: 3.2 : 1 | توان: 5.5 kW", "روغن‌کاری: Oil Bath ISO VG 220", "تلرانس فاصله محوری: ±0.03 mm"),
            useGearboxCover = true
        )
    )

    val glossaryTerms: List<GlossaryTerm> = listOf(
        GlossaryTerm("g_sketch", "Sketch", "ترسیم دوبعدی (اسکچ)", "اِسکِچ", "ترسیم", "S / Ctrl+8", "محیط ترسیم منحنی‌ها و کانتورهای دوبعدی روی یک صفحه یا وجه صاف پیش از حجم‌دهی.", "برای ساخت پروفیل یک شفت یا سوراخ ابتدا وارد Sketch می‌شویم."),
        GlossaryTerm("g_smart_dim", "Smart Dimension", "اندازه‌گذاری هوشمند", "اسمارت دایمِنشِن", "ترسیم", "Mouse Gesture Up", "تعیین دقیق طول، زاویه، شعاع یا قطر برای مقید کردن (Fully Defined) اسکچ.", "تبدیل خط آبی به مشکی با دادن اندازه 45mm بین دو یال."),
        GlossaryTerm("g_extrude_boss", "Extruded Boss/Base", "حجم‌دهی خطی (اکسترود)", "اِکسترودِد باس", "مدل‌سازی 3D", "—", "امتداد دادن یک Sketch بسته در راستای عمود برای تبدیل آن به حجم سه‌بعدی.", "ساخت یک پلیت مستطیلی به ضخامت 12mm با حالت Mid Plane."),
        GlossaryTerm("g_extrude_cut", "Extruded Cut", "برش خطی", "اِکسترودِد کات", "مدل‌سازی 3D", "—", "حذف ماده از جسم سه‌بعدی در امتداد مشخص با شرایط Through All یا Blind.", "ایجاد شیار جاخار یا سوراخ عبوری روی بدنه."),
        GlossaryTerm("g_revolve", "Revolved Boss/Base", "حجم‌دهی دورانی", "ریوالو", "مدل‌سازی 3D", "—", "چرخاندن یک مقطع دوبعدی حول یک محور مرکزی (Centerline) برای ساخت قطعات متقارن.", "مدل‌سازی شفت پله‌دار، فلنج، پولی یا پیستون."),
        GlossaryTerm("g_fillet", "Fillet", "گرد کردن لبه (فیلت)", "فیلِت", "پرداخت لبه", "—", "ایجاد قوس نرم روی لبه‌های تیز بیرونی یا داخلی برای کاهش تمرکز تنش و زیبایی.", "اعمال Fillet با شعاع R3mm در گلوگاه پله شفت."),
        GlossaryTerm("g_chamfer", "Chamfer", "پخ زدن لبه (چمفر)", "چَمفِر", "پرداخت لبه", "—", "ایجاد سطح مورب روی لبه تیز (به صورت زاویه-فاصله یا فاصله-فاصله) برای مونتاژ آسان‌تر.", "پخ 1x45° در سر شفت جهت جا زدن راحت بلبرینگ."),
        GlossaryTerm("g_shell", "Shell", "پوسته‌کردن / توخالی‌سازی", "شِل", "مدل‌سازی 3D", "—", "خالی کردن داخل جسم توپر و حفظ دیواره با ضخامت یکنواخت، همراه با حذف وجوه انتخابی.", "تبدیل یک قالب بلوک به محفظه پلاستیکی با دیواره 2.5mm."),
        GlossaryTerm("g_rib", "Rib", "تیغه تقویتی (ریب)", "ریب", "مدل‌سازی 3D", "—", "ساخت دیواره‌های تقویتی مثلثی یا مستطیلی از یک Sketch خطی ساده بدون نیاز به کانتور بسته.", "تقویت گوشه براکت L-شکل بین کف و دیواره عمودی."),
        GlossaryTerm("g_draft", "Draft", "شیب خروج قالب (درفت)", "دِرَفت", "قالب و ریخته", "—", "زاویه‌دار کردن دیواره‌های عمودی قطعه برای خروج آسان از قالب تزریق پلاستیک یا ریخته‌گری.", "اعمال زاویه 2 درجه روی دیواره‌های بدنه گیره ریخته‌گری."),
        GlossaryTerm("g_sweep", "Swept Boss/Base", "حجم‌دهی مسیرمحور", "سوئیپ", "پیشرفته", "—", "حرکت دادن یک پروفیل (Profile) در طول یک مسیر منحنی (Path) برای ساخت اشکال لوله‌ای.", "مدل‌سازی لوله خم‌خورده هیدرولیک، فنر یا دسته آچار."),
        GlossaryTerm("g_loft", "Lofted Boss/Base", "انتقال مقطع (لافت)", "لافت", "پیشرفته", "—", "اتصال نرم و تدریجی دو یا چند مقطع متفاوت در صفحات مجزا با امکان افزودن منحنی راهنما.", "تبدیل مقطع دایره‌ای لوله به مقطع مربعی در یک هود صنعتی."),
        GlossaryTerm("g_hole_wizard", "Hole Wizard", "ایجاد سوراخ استاندارد", "هول ویزارد", "مدل‌سازی 3D", "—", "تولید خودکار سوراخ‌های پیچ، خزینه، مخروطی و قلاویز بر اساس جداول ISO/DIN/ANSI.", "ساخت سوراخ رزوه‌دار M10x1.5 یا Counterbore پیچ آلن."),
        GlossaryTerm("g_pattern", "Linear / Circular Pattern", "الگوی تکرار خطی و دایره‌ای", "پَتِرن", "مدل‌سازی 3D", "—", "تکثیر منظم فیچرها، وجوه یا بدنه‌ها در راستای خطوط یا حول یک محور.", "تکرار 8 سوراخ پیچ روی دایره فلنج یا 24 دندانه چرخ‌دنده."),
        GlossaryTerm("g_mate", "Mate (Assembly)", "قید مونتاژی", "مِیت", "مونتاژ", "Alt+Drag", "تعریف روابط موقعیتی و حرکتی بین قطعات در محیط Assembly (هم‌مرکزی، انطباق، فاصله).", "مقید کردن شفت درون سوراخ هوزینگ با Concentric و Coincident."),
        GlossaryTerm("g_interference", "Interference Detection", "تشخیص تداخل قطعات", "اینترفیرِنس دتِکشِن", "مونتاژ", "—", "بررسی برخورد ناخواسته یا هم‌پوشانی حجمی بین قطعات یک مجموعه مونتاژشده.", "یافتن برخورد پیچ با دیواره داخلی پیش از ارسال نقشه به ساخت."),
        GlossaryTerm("g_exploded", "Exploded View", "نمای انفجاری", "اِکسپلودِد ویو", "مونتاژ", "—", "جدا کردن بصری قطعات مونتاژشده در امتداد محورها برای نمایش ترتیب اسمبلی.", "تهیه نمای انفجاری گیربکس به همراه جدول BOM."),
        GlossaryTerm("g_section_view", "Section View", "نمای برش‌خورده", "سِکشِن ویو", "نقشه‌کشی", "—", "برش فرضی مدل در نقشه یا محیط سه‌بعدی جهت مشاهده حفره‌ها و جزئیات داخلی.", "برش کامل A-A از وسط بلبرینگ و پوسته هوزینگ."),
        GlossaryTerm("g_gdt", "GD&T (Geometric Tolerance)", "تلرانس‌گذاری هندسی", "جی‌دی‌اند‌تی", "نقشه‌کشی", "—", "سیستم استاندارد نمادها برای کنترل شکل، جهت‌گیری، موقعیت و لنگی قطعات نسبت به مبنا.", "تعیین هم‌محوری 0.02mm نسبت به Datum A."),
        GlossaryTerm("g_bom", "Bill of Materials (BOM)", "جدول لیست قطعات", "بی‌آو‌اِم", "نقشه‌کشی", "—", "جدول خودکار در نقشه مونتاژی شامل شماره قطعه، نام، جنس و تعداد هر جزء.", "استخراج لیست خرید و ساخت برای مجموعه جک مکانیکی."),
        GlossaryTerm("g_sheet_metal", "Sheet Metal (K-Factor)", "ورق‌کاری و ضریب خنثی", "شیت مِتال", "صنعتی", "—", "محیط تخصصی طراحی قطعات ورقی با محاسبه کشش ورق در خم و استخراج فایل گسترده.", "طراحی باکس تابلو برق 1.5mm و خروجی DXF برای لیزر."),
        GlossaryTerm("g_weldments", "Weldments", "سازه‌های جوشی", "وِلدمِنتس", "صنعتی", "—", "طراحی شاسی و اسکلت فلزی با پروفیل‌های استاندارد و تولید خودکار لیست برش (Cut List).", "ساخت شاسی دستگاه CNC با پروفیل 40x40x3."),
        GlossaryTerm("g_simulation", "Static Simulation (FEA)", "تحلیل تنش المان محدود", "سیمولیشِن", "تحلیل", "—", "تقسیم مدل به المان‌های مش و محاسبه تنش Von Mises، تغییر شکل و ضریب اطمینان.", "بررسی ضریب اطمینان بازوی جک تحت بار 15 کیلو‌نیوتن."),
        GlossaryTerm("g_rebuild", "Rebuild / Force Rebuild", "بازسازی درخت طراحی", "ریبیلد", "عمومی", "Ctrl+B / Ctrl+Q", "به‌روزرسانی محاسبات هندسی مدل پس از تغییر ابعاد یا فرمول‌های طراحی.", "رفع علامت چراغ راهنمایی در درخت FeatureManager با Ctrl+Q.")
    )

    val engineeringTables: List<EngineeringTable> = listOf(
        EngineeringTable(
            id = "tbl_metric_threads",
            titleFa = "جدول استاندارد رزوه متریک ISO (گام درشت و مته قلاویز)",
            titleEn = "ISO Metric Coarse Threads & Tap Drill Sizes",
            subtitle = "مقادیر استاندارد برای سوراخ‌های رزوه‌دار (Tapped Holes) در Hole Wizard",
            columns = listOf("سایز", "گام (mm)", "مته قلاویز (mm)", "آچارخور شش‌گوش"),
            rows = listOf(
                listOf("M4", "0.70", "3.3", "7 mm"),
                listOf("M5", "0.80", "4.2", "8 mm"),
                listOf("M6", "1.00", "5.0", "10 mm"),
                listOf("M8", "1.25", "6.8", "13 mm"),
                listOf("M10", "1.50", "8.5", "16 / 17 mm"),
                listOf("M12", "1.75", "10.2", "18 / 19 mm"),
                listOf("M16", "2.00", "14.0", "24 mm"),
                listOf("M20", "2.50", "17.5", "30 mm"),
                listOf("M24", "3.00", "21.0", "36 mm")
            )
        ),
        EngineeringTable(
            id = "tbl_bearings_6200",
            titleFa = "جدول ابعاد بلبرینگ‌های شیارعمیق سری 6200",
            titleEn = "Deep Groove Ball Bearings — ISO Series 6200",
            subtitle = "ابعاد استاندارد برای طراحی نشیمنگاه شفت و هوزینگ (میلی‌متر)",
            columns = listOf("کد بلبرینگ", "قطر داخلی (d)", "قطر خارجی (D)", "عرض (B)"),
            rows = listOf(
                listOf("6200", "10 mm", "30 mm", "9 mm"),
                listOf("6201", "12 mm", "32 mm", "10 mm"),
                listOf("6202", "15 mm", "35 mm", "11 mm"),
                listOf("6203", "17 mm", "40 mm", "12 mm"),
                listOf("6204", "20 mm", "47 mm", "14 mm"),
                listOf("6205", "25 mm", "52 mm", "15 mm"),
                listOf("6206", "30 mm", "62 mm", "16 mm"),
                listOf("6208", "40 mm", "80 mm", "18 mm")
            )
        ),
        EngineeringTable(
            id = "tbl_sheet_kfactor",
            titleFa = "راهنمای K-Factor و حداقل شعاع خم ورق‌کاری",
            titleEn = "Sheet Metal K-Factor & Bend Allowance Guide",
            subtitle = "برای محاسبه دقیق گسترده ورق (Flatten) در برش لیزر و خم‌کاری",
            columns = listOf("جنس ورق", "خم تند (R < t)", "خم استاندارد (R ≈ t)", "خم بزرگ (R > 2t)"),
            rows = listOf(
                listOf("آلومینیوم نرم", "0.33", "0.40", "0.45"),
                listOf("فولاد نرم (St37)", "0.38", "0.42", "0.47"),
                listOf("استیل (Stainless 304)", "0.40", "0.45", "0.49"),
                listOf("مس و برنج", "0.35", "0.41", "0.46")
            )
        ),
        EngineeringTable(
            id = "tbl_gdt_symbols",
            titleFa = "مرجع سریع نمادهای تلرانس هندسی GD&T",
            titleEn = "ASME Y14.5 / ISO 1101 GD&T Quick Reference",
            subtitle = "دسته‌بندی نمادها و نیاز به Datum",
            columns = listOf("نماد", "نام انگلیسی", "معادل فارسی", "نیاز به Datum"),
            rows = listOf(
                listOf("⏥", "Flatness", "تختی سطح", "خیر (فرم)"),
                listOf("○", "Circularity", "گردی مقطع", "خیر (فرم)"),
                listOf("⊥", "Perpendicularity", "عمود بودن", "بله"),
                listOf("∥", "Parallelism", "موازی بودن", "بله"),
                listOf("◎", "Concentricity", "هم‌مرکزی", "بله"),
                listOf("⌖", "Position", "موقعیت واقعی سوراخ", "بله"),
                listOf("↗", "Circular Runout", "لنگی دایره‌ای", "بله")
            )
        ),
        EngineeringTable(
            id = "tbl_file_formats",
            titleFa = "فرمت‌های فایل SolidWorks و مبدل‌های مهندسی",
            titleEn = "CAD File Formats & Interoperability Matrix",
            subtitle = "کاربرد هر فرمت در انتقال داده بین SolidWorks، CAM، پرینت سه‌بعدی و دستگاه‌های برش",
            columns = listOf("پسوند", "نوع فایل", "کاربرد اصلی", "نکته سازگاری"),
            rows = listOf(
                listOf("SLDPRT", "قطعه بومی", "فایل تک‌قطعه همراه با درخت طراحی", "وابسته به نسخه (2020..2025)"),
                listOf("SLDASM", "مونتاژ بومی", "فایل مجموعه و Mate ها", "نیازمند فایل‌های SLDPRT مرجع"),
                listOf("SLDDRW", "نقشه بومی", "نقشه مهندسی و جدول BOM", "با مدل سه‌بعدی لینک است"),
                listOf("STEP / STP", "تبادل استاندارد", "انتقال دقیق 3D بین نرم‌افزارها", "بدون درخت طراحی؛ بهترین برای CNC"),
                listOf("IGES / IGS", "سطوح استاندارد", "انتقال سطوح قدیمی و قالب", "امکان گسستگی سطوح؛ STEP ارجح است"),
                listOf("STL", "مش مثلثی", "پرینت سه‌بعدی (FDM / SLA)", "فاقد ابعاد دقیق؛ کیفیت Mesh را تنظیم کنید"),
                listOf("DXF / DWG", "نقشه 2D", "برش لیزر، واتر جت و اتوکد", "از Flatten ورق خروجی بگیرید"),
                listOf("PDF", "اسناد مهندسی", "چاپ نقشه کارگاهی و بررسی چشمی", "امکان خروجی 3D PDF نیز وجود دارد")
            )
        )
    )
}
