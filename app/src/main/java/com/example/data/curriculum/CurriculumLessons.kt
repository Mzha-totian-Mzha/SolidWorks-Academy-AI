package com.example.data.curriculum

import com.example.data.model.CourseLevel
import com.example.data.model.Lesson
import com.example.data.model.QuickCheckQuestion

object CurriculumLessons {
    val lessons: List<Lesson> = listOf(
        // --- 1. BASICS & SKETCH ---
        Lesson(
            id = "lesson_ui_planes",
            level = CourseLevel.BASICS,
            titleFa = "شناخت محیط نرم‌افزار و سیستم مختصات",
            titleEn = "Workspace, CommandManager & Reference Planes",
            durationMinutes = 12,
            xpReward = 50,
            summary = "آشنایی با ساختار سه محیط اصلی Part، Assembly و Drawing، درخت طراحی FeatureManager Design Tree و سه صفحه مرجع Front، Top و Right.",
            keyTools = listOf("FeatureManager Design Tree", "CommandManager", "Heads-up View Toolbar", "Origin & Planes"),
            steps = listOf(
                "پس از ایجاد فایل جدید (Ctrl+N)، نوع سند Part را برای مدل‌سازی تک‌قطعه انتخاب کنید.",
                "واحد سیستم را از گوشه پایین-راست (Status Bar) روی MMGS (میلی‌متر، گرم، ثانیه) تنظیم کنید.",
                "صفحات مرجع Front Plane، Top Plane و Right Plane را در FeatureManager بررسی کرده و نسبت به مبدا (Origin) قرارگیری قطعه را برنامه‌ریزی کنید.",
                "با کلیدهای Ctrl+1 تا Ctrl+7 نماهای استاندارد و ایزومتریک را سریع تغییر دهید."
            ),
            shortcuts = listOf("Ctrl + N" to "سند جدید", "Ctrl + 7" to "نمای ایزومتریک", "F" to "بزرگ‌نمایی کامل (Zoom to Fit)", "Space" to "پنجره Orientation"),
            commonMistakes = listOf(
                "شروع طراحی با واحد IPS (اینچ) به جای میلی‌متر MMGS.",
                "عدم استفاده از مبدا (Origin) به عنوان مرکز تقارن قطعه که کار مونتاژ را دشوار می‌کند."
            ),
            versionNote = "پشتیبانی کامل در نسخه‌های SolidWorks 2020 تا 2025 (نوار CommandManager و نوار S در همه نسخه‌ها یکسان است).",
            quickCheck = QuickCheckQuestion(
                prompt = "برای تنظیم واحد اندازه‌گیری میلی‌متر در SolidWorks کدام گزینه استاندارد است؟",
                options = listOf("IPS (Inch, Pound, Second)", "MMGS (Millimeter, Gram, Second)", "CGS (Centimeter, Gram, Second)", "MKS (Meter, Kilogram, Second)"),
                correctIndex = 1,
                explanation = "استاندارد مهندسی مکانیک و نقشه‌های ساخت متریک در SolidWorks حالت MMGS است."
            )
        ),
        Lesson(
            id = "lesson_sketch_relations",
            level = CourseLevel.BASICS,
            titleFa = "ترسیم دوبعدی، Smart Dimension و روابط هندسی",
            titleEn = "2D Sketch, Smart Dimension & Geometric Relations",
            durationMinutes = 18,
            xpReward = 60,
            summary = "تبدیل طرح‌های آبی (Under Defined) به طرح‌های کاملاً مقید مشکی (Fully Defined) با کمک روابط هندسی و اندازه‌گذاری هوشمند.",
            keyTools = listOf("Sketch", "Smart Dimension", "Add Relation", "Trim Entities", "Centerline"),
            steps = listOf(
                "صفحه Front Plane را انتخاب کرده و روی آیکون Sketch کلیک کنید؛ نمای صفحه به صورت خودکار عمود (Normal To) می‌شود.",
                "با ابزارهای Line، Circle و Center Rectangle کانتور اولیه را بدون وسواس روی اندازه دقیق رسم کنید.",
                "روابط هندسی مانند Horizontal، Vertical، Tangent، Concentric و Symmetric را بین خطوط اعمال کنید.",
                "با ابزار Smart Dimension ابعاد اصلی را وارد کنید تا تمام خطوط به رنگ مشکی (Fully Defined) درآیند."
            ),
            shortcuts = listOf("S" to "منوی سریع ابزارها (Shortcut Bar)", "L" to "ابزار Line", "D" to "تایید یا لغو سریع در گوشه تایید", "Ctrl + 8" to "عمود شدن به صفحه (Normal To)"),
            commonMistakes = listOf(
                "رها کردن Sketch در حالت آبی (Under Defined) که در ویرایش‌های بعدی باعث جابه‌جایی ناخواسته هندسه می‌شود.",
                "ایجاد قید اضافی (Over Defined / رنگ قرمز-زرد) با اندازه‌گذاری تکراری."
            ),
            versionNote = "در نسخه‌های 2022 به بعد، Smart Dimension به صورت خودکار خطای کمان و دایره را با پیش‌نمایش دقیق‌تر نشان می‌دهد.",
            quickCheck = QuickCheckQuestion(
                prompt = "رنگ مشکی خطوط در محیط Sketch نشان‌دهنده چیست؟",
                options = listOf("طرح ناقص (Under Defined)", "طرح کاملاً مقید (Fully Defined)", "تداخل قیدها (Over Defined)", "خط کمکی (Construction Geometry)"),
                correctIndex = 1,
                explanation = "خط مشکی یعنی تمام درجات آزادی هندسی با اندازه و رابطه قفل شده و Sketch کاملاً پایدار است."
            )
        ),

        // --- 2. 3D PART MODELING ---
        Lesson(
            id = "lesson_extrude_cut",
            level = CourseLevel.MODELING_3D,
            titleFa = "حجم‌دهی و برش با Extruded Boss/Base و Extruded Cut",
            titleEn = "Extruded Boss/Base & Extruded Cut",
            durationMinutes = 16,
            xpReward = 65,
            summary = "تبدیل پروفیل‌های بسته دوبعدی به حجم سه‌بعدی و ایجاد حفره، شیار و پله با شرایط انتهایی Blind و Mid Plane و Up To Next.",
            keyTools = listOf("Extruded Boss/Base", "Extruded Cut", "Mid Plane", "Through All", "Up To Surface"),
            steps = listOf(
                "یک Sketch بسته و کاملاً مقید بدون خطوط متقاطع رسم کنید.",
                "از تب Features دستور Extruded Boss/Base را اجرا کرده و در بخش Direction 1 نوع Mid Plane را برای حفظ تقارن انتخاب کنید.",
                "روی وجه بالایی مدل جدید Sketch دیگری ایجاد کرده و دایره سوراخ را بکشید.",
                "دستور Extruded Cut را با حالت Through All اجرا کنید تا در صورت تغییر ضخامت قطعه، سوراخ همیشه کامل عبور کند."
            ),
            shortcuts = listOf("E" to "دستور سریع در نوار سفارشی", "Tab" to "مخفی کردن موقت بدنه زیر نشانگر", "Shift + Z" to "بزرگ‌نمایی (Zoom In)"),
            commonMistakes = listOf(
                "استفاده از Blind به جای Through All برای سوراخ‌های سراسری.",
                "وجود دو خط روی هم یا کانتور باز که مانع ایجاد حجم Solid می‌شود."
            ),
            versionNote = "ابزار Instant3D از نسخه 2020+ به شما اجازه می‌دهد با کشیدن فلش آبی، عمق Extrude را زنده تغییر دهید.",
            quickCheck = QuickCheckQuestion(
                prompt = "اگر بخواهید با تغییر ضخامت پلیت، سوراخ همیشه تا انتها باز بماند کدام End Condition بهتر است؟",
                options = listOf("Blind", "Through All", "Offset From Surface", "Draft"),
                correctIndex = 1,
                explanation = "شرط Through All برش را همیشه از کل بدنه فعلی عبور می‌دهد و طراحی را پارامتریک نگه می‌دارد."
            )
        ),
        Lesson(
            id = "lesson_revolve_fillet",
            level = CourseLevel.MODELING_3D,
            titleFa = "قطعات دورانی با Revolve و پرداخت لبه Fillet / Chamfer",
            titleEn = "Revolved Boss/Base, Fillet & Chamfer",
            durationMinutes = 17,
            xpReward = 65,
            summary = "مدل‌سازی شفت‌ها، فلنج‌ها و پولی‌ها با دوران نیم‌مقطع حول محور مرکزی و مهندسی کردن لبه‌های تیز.",
            keyTools = listOf("Revolved Boss/Base", "Centerline", "Fillet", "Chamfer", "Shell", "Rib"),
            steps = listOf(
                "یک Centerline عمودی یا افقی به عنوان محور دوران رسم کنید.",
                "فقط نیمی از مقطع متقارن قطعه را در یک طرف محور بکشید و ابعاد قطری را با عبور از Centerline به صورت قطر (Ø) بدهید.",
                "دستور Revolved Boss/Base را با زاویه 360 درجه اجرا کنید.",
                "در انتهای درخت طراحی، Fillet (گرد کردن) و Chamfer (پخ زدن) را برای کاهش تمرکز تنش و مونتاژ آسان‌تر اعمال کنید."
            ),
            shortcuts = listOf("Alt + Drag" to "رنگ‌آمیزی یا اعمال Appearance سریع"),
            commonMistakes = listOf(
                "اعمال Fillet و Chamfer در ابتدای طراحی قبل از عملیات اصلی (بهتر است همیشه در پایان مدل‌سازی اضافه شوند).",
                "رسم مقطع در هر دو طرف محور که باعث خطای Self-intersecting در Revolve می‌شود."
            ),
            versionNote = "در نسخه 2023+ دستور Fillet پیش‌نمایش هوشمند لبه‌های متقارن را سریع‌تر پیشنهاد می‌دهد.",
            quickCheck = QuickCheckQuestion(
                prompt = "برای اندازه‌گذاری مستقیم «قطر» در Sketch دستور Revolve چه تکنیکی به کار می‌رود؟",
                options = listOf("انتخاب خط و دو بار کلیک", "اندازه‌گذاری بین خط و Centerline و کشیدن نشانگر به سمت مقابل محور", "فقط وارد کردن عدد شعاع در PropertyManager", "استفاده از Offset Entities"),
                correctIndex = 1,
                explanation = "با عبور دادن نشانگر موس از روی Centerline در زمان Smart Dimension، SolidWorks اندازه قطری (Diametric) اعمال می‌کند."
            )
        ),
        Lesson(
            id = "lesson_hole_pattern",
            level = CourseLevel.MODELING_3D,
            titleFa = "سوراخ‌های استاندارد Hole Wizard و تکرار الگو Pattern",
            titleEn = "Hole Wizard, Linear/Circular Pattern & Mirror",
            durationMinutes = 16,
            xpReward = 70,
            summary = "ایجاد سوراخ‌های رزوه‌دار و خزینه استاندارد ISO با Hole Wizard و تکثیر دقیق فیچرها با الگوهای خطی، دایره‌ای و آینه‌ای.",
            keyTools = listOf("Hole Wizard", "Circular Pattern", "Linear Pattern", "Mirror", "Draft"),
            steps = listOf(
                "دستور Hole Wizard را باز کرده و استاندارد ISO، نوع Counterbore یا Tapped Hole و سایز M10 را انتخاب کنید.",
                "در تب Positions روی سطح هدف کلیک کرده و مرکز سوراخ را با Smart Dimension مقید کنید.",
                "برای تکرار سوراخ روی دایره پیچ‌های فلنج، Circular Pattern را انتخاب و محور استوانه‌ای را معرفی کنید.",
                "در قطعات متقارن فقط نصف مدل را ساخته و با Mirror حول صفحه مرکزی آن را کامل کنید."
            ),
            shortcuts = listOf("Ctrl + Q" to "بازسازی کامل قطعه (Force Rebuild)"),
            commonMistakes = listOf(
                "ایجاد سوراخ رزوه با Extruded Cut ساده به جای Hole Wizard که در نقشه‌کشی Hole Callout را تولید نمی‌کند."
            ),
            versionNote = "از نسخه 2024 به بعد Circular Pattern قابلیت ایجاد الگوهای نامتقارن (Asymmetric) را به صورت مستقیم دارد.",
            quickCheck = QuickCheckQuestion(
                prompt = "مزیت اصلی استفاده از Hole Wizard به جای Extruded Cut دایره‌ای چیست؟",
                options = listOf("سرعت رندر کمتر", "ایجاد استاندارد سوراخ، رزوه و تولید خودکار Hole Callout در نقشه", "حذف نیاز به صفحه مرجع", "کاهش حجم فایل فقط در STL"),
                correctIndex = 1,
                explanation = "Hole Wizard مشخصات دقیق استاندارد مثل M10x1.5 یا Counterbore را به محیط Drawing منتقل می‌کند."
            )
        ),

        // --- 3. ADVANCED MODELING ---
        Lesson(
            id = "lesson_sweep_loft",
            level = CourseLevel.ADVANCED,
            titleFa = "حجم‌دهی مسیرمحور Sweep و انتقال مقطع Loft",
            titleEn = "Swept Boss/Base, Lofted Boss/Base & Boundary",
            durationMinutes = 22,
            xpReward = 80,
            summary = "مدل‌سازی لوله‌ها، فنرها، کانال‌ها و قطعات ارگانیک با تغییر تدریجی سطح مقطع بین چند صفحه موازی.",
            keyTools = listOf("Swept Boss/Base", "Lofted Boss/Base", "Boundary Boss/Base", "Guide Curves", "3D Sketch"),
            steps = listOf(
                "برای Sweep، ابتدا Sketch پروفیل (مثلاً دایره لوله) و سپس در صفحه‌ای عمود بر آن، Sketch مسیر (Path) را رسم کنید.",
                "از انحناهای نرم با حداقل شعاع بزرگ‌تر از شعاع پروفیل استفاده کنید تا Sweep دچار پیچ‌خوردگی نشود.",
                "برای Loft، چند Plane موازی ساخته و مقاطع مختلف را در هر صفحه رسم کنید؛ سپس با ترتیب صحیح آن‌ها را انتخاب و Guide Curve اضافه کنید."
            ),
            shortcuts = listOf("Tab" to "تغییر صفحه کاری در حین 3D Sketch"),
            commonMistakes = listOf(
                "تیز بودن گوشه مسیر در Sweep نسبت به قطر پروفیل که خطای Self-intersection ایجاد می‌کند.",
                "عدم هم‌ترازی نقاط سبز رنگ Connector در Loft که باعث پیچش مدل می‌شود."
            ),
            versionNote = "در Sweep نسخه‌های جدید می‌توانید بدون Sketch جداگانه از گزینه Circular Profile برای لوله و سیم استفاده کنید.",
            quickCheck = QuickCheckQuestion(
                prompt = "برای جلوگیری از پیچش غیرعادی بدنه در دستور Loft چه چیزی باید تنظیم شود؟",
                options = listOf("تغییر رنگ بدنه", "تراز کردن نقاط سبز (Connectors) و افزودن Guide Curves", "افزایش ضخامت Shell", "استفاده از Mirror قبل از Loft"),
                correctIndex = 1,
                explanation = "هم‌راستایی نقاط Connector و تعریف منحنی راهنما (Guide Curve) انتقال مقطع بین پروفیل‌ها را کنترل می‌کند."
            )
        ),
        Lesson(
            id = "lesson_surface_parametric",
            level = CourseLevel.ADVANCED,
            titleFa = "مدل‌سازی سطوح Surface، چندبدنه‌ای و طراحی پارامتریک",
            titleEn = "Surface Modeling, Multi-body & Equations",
            durationMinutes = 24,
            xpReward = 85,
            summary = "ساخت پوسته‌های پیچیده، برش و دوخت سطوح (Knit Surface)، ضخامت‌دهی با Thicken و کنترل ابعاد با فرمول‌های Equations.",
            keyTools = listOf("Extruded Surface", "Trim Surface", "Knit Surface", "Thicken", "Equations & Global Variables"),
            steps = listOf(
                "در تب Surfaces با ابزارهای Extruded Surface و Boundary Surface پوسته اولیه با ضخامت صفر را بسازید.",
                "با Trim Surface بخش‌های اضافی سطوح متقاطع را حذف کنید.",
                "تمام سطوح هم‌مرز را با Knit Surface به هم بدوزید و در صورت بسته شدن حجم، گزینه Create Solid را فعال کنید یا از Thicken ضخامت بدهید.",
                "در پوشه Equations متغیرهای سراسری مانند Module و Teeth تعریف کنید تا مدل به صورت پارامتریک به‌روزرسانی شود."
            ),
            shortcuts = listOf("Ctrl + B" to "بازسازی مدل (Rebuild)"),
            commonMistakes = listOf(
                "فراموش کردن Knit Surface قبل از تبدیل پوسته به جسم صلب یا قالب."
            ),
            versionNote = "طراحی چندبدنه‌ای (Multi-body) و Equations در همه نسخه‌های SolidWorks Standard به بالا موجود است.",
            quickCheck = QuickCheckQuestion(
                prompt = "کدام دستور سطوح مجاور با ضخامت صفر را به هم متصل کرده و آماده تبدیل به Solid می‌کند؟",
                options = listOf("Shell", "Knit Surface", "Offset Surface", "Combine"),
                correctIndex = 1,
                explanation = "دستور Knit Surface سطوح مجاور را به یک پوسته یکپارچه دوخته و امکان Create Solid یا Thicken را فراهم می‌کند."
            )
        ),

        // --- 4. ASSEMBLY & MOTION ---
        Lesson(
            id = "lesson_assembly_mates",
            level = CourseLevel.ASSEMBLY,
            titleFa = "مونتاژ قطعات و قیود استاندارد و پیشرفته Mate",
            titleEn = "Assembly, Standard & Mechanical Mates",
            durationMinutes = 20,
            xpReward = 75,
            summary = "مونتاژ مجموعه‌های مکانیکی، تثبیت قطعه پایه (Fix)، اعمال قیود Concentric و Coincident و چرخ‌دنده Gear Mate.",
            keyTools = listOf("Insert Components", "Concentric Mate", "Coincident Mate", "Distance/Angle Mate", "Gear Mate"),
            steps = listOf(
                "اولین قطعه (معمولاً بدنه یا شاسی) را با کلیک روی تیک سبز در مبدا Assembly قرار دهید تا به صورت خودکار Fix شود.",
                "قطعه دوم را با Insert Components وارد کرده و با Concentric Mate محور استوانه‌ای آن را هم‌مرکز کنید.",
                "با Coincident Mate وجوه تکیه‌گاهی را منطبق کرده و درجات آزادی را کنترل کنید.",
                "برای چرخ‌دنده‌ها از Mechanical Mates -> Gear استفاده و نسبت دنده (مثلاً 24:48) را وارد کنید."
            ),
            shortcuts = listOf("Alt + Drag" to "اعمال سریع SmartMate روی لبه یا سطح", "Ctrl + Drag" to "کپی کردن قطعه در مونتاژ"),
            commonMistakes = listOf(
                "شناور گذاشتن (Float) اولین قطعه یا ایجاد قیود متناقض که باعث خطای قرمز Mate Error می‌شود."
            ),
            versionNote = "از نسخه 2022+ مدیریت مونتاژهای بزرگ (Large Design Review) سرعت باز کردن فایل‌های SLDASM را به شکل محسوسی افزایش داده است.",
            quickCheck = QuickCheckQuestion(
                prompt = "برای هم‌محور کردن یک شفت با سوراخ بلبرینگ در محیط Assembly کدام Mate به کار می‌رود؟",
                options = listOf("Parallel", "Concentric", "Tangent", "Symmetric"),
                correctIndex = 1,
                explanation = "قید Concentric محور دو سطح استوانه‌ای یا دایره‌ای را بر هم منطبق می‌کند."
            )
        ),
        Lesson(
            id = "lesson_interference_exploded",
            level = CourseLevel.ASSEMBLY,
            titleFa = "تشخیص تداخل، نمای انفجاری و تحلیل حرکت",
            titleEn = "Interference Detection, Exploded View & Motion Study",
            durationMinutes = 19,
            xpReward = 80,
            summary = "بررسی برخورد قطعات پیش از ساخت واقعی، ساخت نمای انفجاری برای کاتالوگ و شبیه‌سازی حرکت با موتور چرخشی.",
            keyTools = listOf("Interference Detection", "Exploded View", "Explode Line Sketch", "Motion Study", "Rotary Motor"),
            steps = listOf(
                "از تب Evaluate ابزار Interference Detection را اجرا کرده و گزینه Treat coincidence as interference را بررسی کنید.",
                "برای نمایش ترتیب مونتاژ، Exploded View را باز کرده و قطعات را در محورهای X/Y/Z به ترتیب جدا کنید.",
                "با Explode Line Sketch خطوط راهنمای مسیر مونتاژ را رسم کنید.",
                "در تب Motion Study یک Rotary Motor به شفت ورودی اضافه کرده و حرکت مکانیزم را ضبط کنید."
            ),
            shortcuts = listOf("Right Click -> Collapse" to "بستن سریع نمای انفجاری"),
            commonMistakes = listOf(
                "نادیده گرفتن تداخل رزوه یا پین‌ها در مونتاژ پیش از صدور نقشه ساخت."
            ),
            versionNote = "تحلیل Basic Motion و Rotary Motor در همه نسخه‌ها هست، اما Motion Analysis دینامیکی با نیرو و اصطکاک نیازمند افزونه SolidWorks Motion (Premium) است.",
            quickCheck = QuickCheckQuestion(
                prompt = "کدام ابزار حجم برخورد ناخواسته بین قطعات مونتاژشده را با هایلایت قرمز محاسبه می‌کند؟",
                options = listOf("Mass Properties", "Interference Detection", "Measure", "Draft Analysis"),
                correctIndex = 1,
                explanation = "Interference Detection تداخل حجمی قطعات در مونتاژ و حتی برخورد رزوه‌ها را به دقت مشخص می‌کند."
            )
        ),

        // --- 5. DRAWING & GD&T ---
        Lesson(
            id = "lesson_drawing_views",
            level = CourseLevel.DRAWING,
            titleFa = "تولید نقشه‌های مهندسی، برش Section و بزرگ‌نمایی Detail",
            titleEn = "Drawing Sheets, Standard Views, Section & Detail",
            durationMinutes = 18,
            xpReward = 70,
            summary = "تبدیل مدل سه‌بعدی به نقشه استاندارد کارگاهی با نماهای سه‌گانه، برش کامل و نیم‌برش و نمای بزرگ‌نمایی.",
            keyTools = listOf("Model View", "Projected View", "Section View", "Detail View", "Center Mark", "BOM"),
            steps = listOf(
                "فایل Drawing جدید با استاندارد ISO (A4 یا A3) بسازید و در Sheet Properties نوع نمایش First Angle یا Third Angle را انتخاب کنید.",
                "نمای اصلی (Front) را با Model View قرار داده و نماهای Top و Right و Isometric را به صورت خودکار تصویر کنید.",
                "برای دیدن جزئیات داخلی شفت یا هوزینگ، Section View را با خط برش عبوری از مرکز بکشید.",
                "در نقشه‌های مونتاژی با Bill of Materials جدول قطعات و با Auto Balloon شماره‌گذاری قطعات را اضافه کنید."
            ),
            shortcuts = listOf("Space" to "انتخاب سریع نمای پایه هنگام درج"),
            commonMistakes = listOf(
                "تایپ دستی ابعاد به جای انتقال پارامترهای مدل با Model Items یا تنظیم اشتباه مقیاس برگه."
            ),
            versionNote = "در نسخه 2024+ ابزار Detailing Mode امکان ویرایش سریع نقشه‌های سنگین بدون بارگذاری کامل مدل سه‌بعدی را می‌دهد.",
            quickCheck = QuickCheckQuestion(
                prompt = "برای نمایش فضای داخلی یک پوسته بسته یا بلبرینگ در نقشه مهندسی از کدام نما استفاده می‌شود؟",
                options = listOf("Detail View", "Section View", "Auxiliary View", "Crop View"),
                correctIndex = 1,
                explanation = "Section View قطعه را با یک صفحه فرضی برش داده و هاشور مقطع را نمایش می‌دهد."
            )
        ),
        Lesson(
            id = "lesson_gdt_tolerances",
            level = CourseLevel.DRAWING,
            titleFa = "اندازه‌گذاری صنعتی، تلرانس انطباقات و GD&T",
            titleEn = "Dimensioning, Fit Tolerances & GD&T",
            durationMinutes = 21,
            xpReward = 85,
            summary = "اعمال تلرانس‌های ابعادی (H7/g6)، تعریف مبناهای Datum و نمادهای تلرانس هندسی مثل هم‌محوری و عمودیت.",
            keyTools = listOf("Geometric Tolerance (GD&T)", "Datum Feature", "Surface Finish", "Hole Callout", "Fit Tolerance"),
            steps = listOf(
                "در PropertyManager اندازه، نوع Tolerance را روی Fit گذاشته و انطباق سوراخ و شفت (مثلاً H7 و g6) را انتخاب کنید.",
                "صفحه یا محور مرجع را با Datum Feature (مانند A و B) مشخص نمایید.",
                "نماد Geometric Tolerance را انتخاب کرده و کنترل‌هایی مثل Concentricity، Perpendicularity یا Runout را نسبت به Datum A تعریف کنید.",
                "نماد صافی سطح (Surface Finish / Ra 1.6) را روی سطوح نشیمنگاه بلبرینگ قرار دهید."
            ),
            shortcuts = listOf("Alt + 0177" to "نماد ±", "Alt + 0216" to "نماد قطر Ø"),
            commonMistakes = listOf(
                "اعمال تلرانس بیش از حد تنگ روی همه ابعاد که هزینه ماشین‌کاری را چند برابر می‌کند."
            ),
            versionNote = "رابط ویرایشگر GD&T از SolidWorks 2022 به صورت مستقیم در کنار نقشه باز می‌شود.",
            quickCheck = QuickCheckQuestion(
                prompt = "در نام‌گذاری تلرانس انطباقی ISO 286، حرف بزرگ (مانند H7) مربوط به کدام قطعه است؟",
                options = listOf("شفت (Shaft)", "سوراخ (Hole)", "زاویه پخ (Chamfer)", "رزوه خارجی"),
                correctIndex = 1,
                explanation = "در استاندارد ISO حروف بزرگ (مثل H7) برای سوراخ و حروف کوچک (مثل g6) برای شفت استفاده می‌شوند."
            )
        ),

        // --- 6. INDUSTRIAL & SHEET METAL ---
        Lesson(
            id = "lesson_sheet_metal",
            level = CourseLevel.INDUSTRIAL,
            titleFa = "طراحی ورق‌کاری Sheet Metal و گسترده برش لیزر Flatten",
            titleEn = "Sheet Metal, Base Flange, Edge Flange & Flatten",
            durationMinutes = 20,
            xpReward = 80,
            summary = "طراحی کابینت‌ها و براکت‌های ورقی با محاسبه دقیق طول خم (K-Factor) و استخراج نقشه گسترده DXF برای برش لیزر.",
            keyTools = listOf("Base Flange/Tab", "Edge Flange", "Hem", "K-Factor", "Flatten", "Export to DXF"),
            steps = listOf(
                "با ابزار Base Flange ضخامت ورق (مثلاً 2mm) و شعاع خم داخلی استاندارد را تعریف کنید.",
                "لبه ها را با Edge Flange بالا آورده و مقدار K-Factor (معمولاً 0.42 تا 0.45 برای خم‌کاری هوایی) را وارد نمایید.",
                "برای لبه‌های ایمن از ابزار Hem و برای تقویت زاویه از Gusset استفاده کنید.",
                "در پایان روی دکمه Flatten کلیک کرده و مستقیم فایل DXF مخصوص دستگاه CNC و لیزر خروجی بگیرید."
            ),
            shortcuts = listOf("Right Click Face -> Export to DXF" to "خروجی سریع برش لیزر"),
            commonMistakes = listOf(
                "طراحی قطعه ورقی با Extrude ساده که هنگام خم‌کاری در کارگاه طول گسترده اشتباه می‌دهد."
            ),
            versionNote = "ابزارهای Sheet Metal در همه نسخه‌ها موجود هستند و در 2024+ جدول ضخامت و رهایی گوشه‌ها (Corner Relief) بهبود یافته است.",
            quickCheck = QuickCheckQuestion(
                prompt = "خروجی استاندارد و آماده برای برش لیزر CNC از حالت گسترده ورق (Flatten) کدام فرمت است؟",
                options = listOf("STL", "DXF / DWG", "SLDASM", "STEP"),
                correctIndex = 1,
                explanation = "فایل دوبعدی DXF/DWG خطوط برش و خط خم دقیق را مستقیماً به نرم‌افزار دستگاه لیزر و پانچ منتقل می‌کند."
            )
        ),
        Lesson(
            id = "lesson_weldments_molds",
            level = CourseLevel.INDUSTRIAL,
            titleFa = "سازه‌های جوشی Weldments، پروفیل‌ها و اصول قالب‌سازی",
            titleEn = "Weldments, Structural Member & Mold Tools",
            durationMinutes = 22,
            xpReward = 85,
            summary = "طراحی شاسی‌های صنعتی با پروفیل‌های قوطی و ناودانی، برش اتصالات با Trim/Extend و جداسازی نری و مادگی قالب تزریق.",
            keyTools = listOf("Structural Member", "Trim/Extend", "Cut List", "Parting Line", "Tooling Split"),
            steps = listOf(
                "اسکلت سه‌بعدی شاسی را با 3D Sketch ترسیم کنید.",
                "با Structural Member پروفیل‌های استاندارد (پروفیل مربعی، IPE یا لوله) را روی خطوط قرار دهید.",
                "تداخل گوشه پروفیل‌ها را با Trim/Extend به صورت دقیق فارسی‌بر یا هم‌تراز برش دهید و جدول Cut List بگیرید.",
                "در قالب‌سازی، پس از اعمال Scale برای انقباض پلاستیک و Draft Analysis، با Parting Line و Tooling Split دو نیمه Core و Cavity را جدا کنید."
            ),
            shortcuts = listOf("Tab" to "تغییر صفحه در 3D Sketch"),
            commonMistakes = listOf(
                "فراموش کردن ضریب انقباض (Shrinkage Scale) و زاویه خروج (Draft Angle) در طراحی قالب تزریق."
            ),
            versionNote = "ابزارهای Weldments و Mold Tools در نسخه Standard موجودند، اما Routing لوله‌کشی صنعتی نیازمند SolidWorks Premium است.",
            quickCheck = QuickCheckQuestion(
                prompt = "کدام ابزار در محیط قالب‌سازی شیب دیواره قطعه را برای خروج آسان از قالب بررسی می‌کند؟",
                options = listOf("Draft Analysis", "Shell", "Rib", "Flatten"),
                correctIndex = 0,
                explanation = "Draft Analysis با کدگذاری رنگی، دیواره‌های بدون شیب خروج یا دارای آندرکات (Undercut) را نمایش می‌دهد."
            )
        ),

        // --- 7. SIMULATION & FEA ---
        Lesson(
            id = "lesson_simulation_static",
            level = CourseLevel.SIMULATION,
            titleFa = "تحلیل تنش استاتیکی، تغییر شکل و ضریب اطمینان (FEA)",
            titleEn = "Static Stress, Displacement & Factor of Safety",
            durationMinutes = 23,
            xpReward = 90,
            summary = "سنجش استحکام قطعه در برابر بارگذاری مکانیکی با تعریف جنس، تکیه‌گاه، نیرو، مش‌بندی (Mesh) و تحلیل تنش فون‌میزز.",
            keyTools = listOf("Simulation Static Study", "Apply Material", "Fixed Geometry", "Force / Torque", "Mesh", "Von Mises Stress"),
            steps = listOf(
                "افزونه SolidWorks Simulation را فعال کرده و یک Static Study جدید بسازید.",
                "جنس قطعه (مثلاً Alloy Steel یا Aluminum 6061) را با مشخصات Yield Strength معتبر انتخاب کنید.",
                "قید تکیه‌گاهی (Fixed Geometry) را روی سطوح پیچ‌خور و نیرو (Force) را بر حسب نیوتن روی سطح بارگذاری اعمال کنید.",
                "Mesh را تولید کرده، تحلیل را Run کنید و نمودارهای Von Mises Stress، Displacement و Factor of Safety (FOS) را تفسیر کنید."
            ),
            shortcuts = listOf("Right Click Study -> Run" to "اجرای محاسبات المان محدود"),
            commonMistakes = listOf(
                "اتکا به رنگ قرمز تنش در گوشه تیز بدون بررسی همگرایی مش (Stress Singularity).",
                "انتخاب تکیه‌گاه صلب بیش از حد که تغییر شکل واقعی را پنهان می‌کند."
            ),
            versionNote = "Simulation Xpress برای تک‌قطعه در همه نسخه‌ها هست، اما تحلیل مونتاژ، حرارتی، مودال و خستگی (Fatigue) نیازمند لایسنس Simulation Professional / Premium است.",
            quickCheck = QuickCheckQuestion(
                prompt = "برای قضاوت درباره تسلیم شدن یا نشدن یک قطعه فولادی شکل‌پذیر کدام معیار تنش در Simulation بررسی می‌شود؟",
                options = listOf("Von Mises Stress در مقایسه با Yield Strength", "فقط حجم قطعه", "چگالی ماده", "تعداد گره‌های مش"),
                correctIndex = 0,
                explanation = "در مواد نرم (Ductile) مانند فولاد، زمانی که تنش معادل Von Mises از تنش تسلیم (Yield Strength) کمتر باشد، قطعه دچار تغییر شکل دائمی نمی‌شود."
            )
        ),
        Lesson(
            id = "lesson_simulation_thermal_modal",
            level = CourseLevel.SIMULATION,
            titleFa = "آشنایی با تحلیل حرارتی، مودال (فرکانس طبیعی) و خستگی",
            titleEn = "Thermal, Frequency (Modal) & Fatigue Analysis",
            durationMinutes = 20,
            xpReward = 90,
            summary = "بررسی توزیع دما و تنش حرارتی، یافتن فرکانس‌های تشدید (Resonance) در قطعات دوار و تخمین عمر خستگی تحت بارهای سیکلی.",
            keyTools = listOf("Thermal Study", "Convection", "Frequency Study", "Fatigue Study", "Simulation License Tiers"),
            steps = listOf(
                "در Thermal Study دمای منبع گرما و ضریب جابه‌جایی هوا (Convection) را روی پره‌های خنک‌کننده تعریف کنید.",
                "در Frequency Study فرکانس‌های طبیعی سازه را استخراج کنید تا از فرکانس کاری الکتروموتور فاصله کافی داشته باشد.",
                "در Fatigue Study داده‌های تنش تحلیل استاتیکی را با منحنی S-N متریال ترکیب کنید تا عمر سیکلی قطعه برآورد شود."
            ),
            shortcuts = listOf("Plot Tools -> Probe" to "خواندن دقیق عدد دما یا تنش در هر نقطه"),
            commonMistakes = listOf(
                "فراموش کردن انتقال دمای تحلیل حرارتی به تحلیل استاتیکی برای محاسبه انبساط حرارتی."
            ),
            versionNote = "توجه مهم مهندسی: تحلیل‌های Thermal، Frequency و Fatigue به صورت کامل تنها در بسته‌های SolidWorks Simulation Professional و Premium در دسترس هستند.",
            quickCheck = QuickCheckQuestion(
                prompt = "هدف اصلی انجام تحلیل Frequency (مودال) برای یک شاسی یا شفت چیست؟",
                options = listOf("یافتن وزن نهایی قطعه", "جلوگیری از پدیده تشدید (Resonance) با فرکانس کاری موتور", "محاسبه طول برش لیزر", "ایجاد نمای انفجاری"),
                correctIndex = 1,
                explanation = "اگر فرکانس تحریک موتور با یکی از فرکانس‌های طبیعی سازه برابر شود، ارتعاشات مخرب تشدید رخ می‌دهد."
            )
        )
    )
}
