package com.example.data.curriculum

import com.example.data.model.QuizCategory
import com.example.data.model.QuizQuestion

object CurriculumQuizzes {
    val categories: List<QuizCategory> = listOf(
        QuizCategory(
            id = "cat_basics",
            titleFa = "مقدماتی و Sketch",
            titleEn = "Basics & 2D Sketch",
            descriptionFa = "واحدها، صفحات مرجع، روابط هندسی و Smart Dimension",
            timeLimitSeconds = 180
        ),
        QuizCategory(
            id = "cat_modeling",
            titleFa = "مدل‌سازی سه‌بعدی و پیشرفته",
            titleEn = "3D Features, Sweep & Loft",
            descriptionFa = "Extrude، Revolve، Hole Wizard، Pattern، Sweep و Loft",
            timeLimitSeconds = 210
        ),
        QuizCategory(
            id = "cat_assembly",
            titleFa = "مونتاژ و مکانیزم‌ها",
            titleEn = "Assembly & Motion",
            descriptionFa = "انواع Mate، تشخیص تداخل، Exploded View و Motion Study",
            timeLimitSeconds = 180
        ),
        QuizCategory(
            id = "cat_drawing_ind",
            titleFa = "نقشه‌کشی، GD&T و ورق‌کاری",
            titleEn = "Drawing, GD&T & Sheet Metal",
            descriptionFa = "برش، تلرانس انطباقی، K-Factor، سازه‌های جوشی و Simulation",
            timeLimitSeconds = 240
        ),
        QuizCategory(
            id = "cat_cswa_challenge",
            titleFa = "آزمون جامع شبیه‌ساز CSWA",
            titleEn = "Full CSWA Timed Challenge",
            descriptionFa = "ترکیب سوالات تخصصی از تمام بخش‌ها برای ارزیابی سطح مهندسی",
            timeLimitSeconds = 300
        )
    )

    val questions: List<QuizQuestion> = listOf(
        // Basics
        QuizQuestion(
            id = "q1",
            categoryId = "cat_basics",
            topicTag = "Sketch Status",
            questionFa = "اگر در نوار پایین صفحه عبارت Under Defined نمایش داده شود و خطوط اسکچ آبی باشند، چه مفهومی دارد؟",
            options = listOf(
                "قطعه آماده پرینت سه‌بعدی است",
                "برخی ابعاد یا قیود هندسی اسکچ هنوز مشخص نشده‌اند",
                "اسکچ دارای قیدهای متناقض و اضافی است",
                "فایل دچار خطای بازسازی شده است"
            ),
            correctIndex = 1,
            explanationFa = "خط آبی (Under Defined) یعنی هنوز درجات آزادی برای حرکت یا تغییر اندازه نقاط وجود دارد."
        ),
        QuizQuestion(
            id = "q2",
            categoryId = "cat_basics",
            topicTag = "Shortcut Keys",
            questionFa = "کدام کلید میانبر صفحه ترسیم Sketch را دقیقاً روبه‌روی دید کاربر (Normal To) قرار می‌دهد؟",
            options = listOf("Ctrl + 7", "Ctrl + 8", "Ctrl + 1", "Shift + F"),
            correctIndex = 1,
            explanationFa = "کلیدهای Ctrl + 8 نمای عمود بر صفحه یا سطح انتخاب‌شده (Normal To) را فعال می‌کنند."
        ),
        QuizQuestion(
            id = "q3",
            categoryId = "cat_basics",
            topicTag = "Sketch Geometry",
            questionFa = "خطوط خط‌چین (Construction Geometry / Centerline) چه نقشی در عملیات Extrude دارند؟",
            options = listOf(
                "به عنوان لبه اصلی حجم در نظر گرفته می‌شوند",
                "فقط نقش کمکی و تقارن دارند و در تولید حجم دخالت نمی‌کنند",
                "باعث خطای Open Contour می‌شوند",
                "ضخامت قطعه را دو برابر می‌کنند"
            ),
            correctIndex = 1,
            explanationFa = "خطوط Construction فقط برای قیدگذاری، آینه‌کردن (Mirror) و محور دوران کاربرد دارند."
        ),
        QuizQuestion(
            id = "q4",
            categoryId = "cat_basics",
            topicTag = "Units",
            questionFa = "تغییر سریع واحد فایل فعال از میلی‌متر به اینچ از کدام بخش سریع‌تر انجام می‌شود؟",
            options = listOf(
                "نوار Status Bar در گوشه پایین-راست صفحه",
                "حذف فایل و ساخت دوباره",
                "فقط از تب Simulation",
                "منوی Help -> About"
            ),
            correctIndex = 0,
            explanationFa = "در گوشه پایین-راست صفحه می‌توان واحد را سریع بین MMGS، IPS و CGS تغییر داد."
        ),
        QuizQuestion(
            id = "q5",
            categoryId = "cat_basics",
            topicTag = "Relations",
            questionFa = "برای هم‌مرکز کردن دو دایره در محیط Sketch کدام رابطه هندسی اعمال می‌شود؟",
            options = listOf("Collinear", "Concentric", "Coincident", "Tangent"),
            correctIndex = 1,
            explanationFa = "رابطه Concentric مرکز دو دایره یا کمان را بر هم منطبق می‌کند."
        ),

        // 3D Modeling
        QuizQuestion(
            id = "q6",
            categoryId = "cat_modeling",
            topicTag = "Extrude Conditions",
            questionFa = "کدام گزینه در دستور Extruded Boss/Base حجم را به صورت مساوی به دو طرف صفحه ترسیم امتداد می‌دهد؟",
            options = listOf("Blind", "Mid Plane", "Up To Vertex", "Through All"),
            correctIndex = 1,
            explanationFa = "حالت Mid Plane صفحه Sketch را دقیقاً در مرکز تقارن ضخامت قطعه قرار می‌دهد."
        ),
        QuizQuestion(
            id = "q7",
            categoryId = "cat_modeling",
            topicTag = "Hole Wizard",
            questionFa = "برای ایجاد سوراخ پیچ آلن که سر پیچ کاملاً هم‌سطح یا داخل قطعه بنشیند از کدام نوع Hole Wizard استفاده می‌شود؟",
            options = listOf("Countersink", "Counterbore", "Straight Tap", "Slot"),
            correctIndex = 1,
            explanationFa = "سوراخ پله‌دار استوانه‌ای برای سر پیچ آلن (Socket Head Cap Screw) به نام Counterbore شناخته می‌شود."
        ),
        QuizQuestion(
            id = "q8",
            categoryId = "cat_modeling",
            topicTag = "Sweep vs Loft",
            questionFa = "تفاوت اصلی دستور Lofted Boss/Base با Swept Boss/Base در چیست؟",
            options = listOf(
                "Loft فقط برای برش استفاده می‌شود",
                "Sweep یک پروفیل را در طول مسیر می‌کشد، ولی Loft چند مقطع متفاوت را به هم پیوند می‌دهد",
                "Sweep فقط روی صفحه Top کار می‌کند",
                "Loft نیازی به Sketch ندارد"
            ),
            correctIndex = 1,
            explanationFa = "در Loft امکان تغییر شکل تدریجی بین مقاطع مختلف (مثلاً دایره به مربع) وجود دارد."
        ),
        QuizQuestion(
            id = "q9",
            categoryId = "cat_modeling",
            topicTag = "Feature Order",
            questionFa = "بهترین زمان برای اضافه کردن Fillet و Chamfer به یک قطعه مکانیکی چه زمانی است؟",
            options = listOf(
                "بلافاصله روی اولین Sketch دوبعدی",
                "در مراحل پایانی درخت طراحی پس از تکمیل فیچرهای اصلی",
                "فقط در محیط Drawing",
                "قبل از ایجاد مبدا"
            ),
            correctIndex = 1,
            explanationFa = "قرار دادن Fillet و Chamfer در انتهای درخت طراحی از شکستن وابستگی (Parent-Child Errors) جلوگیری می‌کند."
        ),
        QuizQuestion(
            id = "q10",
            categoryId = "cat_modeling",
            topicTag = "Shell",
            questionFa = "در دستور Shell اگر هیچ وجهی از مکعب را در کادر Faces to Remove انتخاب نکنید چه رخ می‌دهد؟",
            options = listOf(
                "کل قطعه حذف می‌شود",
                "یک جسم توخالی کاملاً بسته در داخل مکعب ایجاد می‌شود",
                "خطای Rebuild رخ می‌دهد",
                "قطعه به ورق‌کاری تبدیل می‌شود"
            ),
            correctIndex = 1,
            explanationFa = "Shell بدون انتخاب وجه باز، یک حفره داخلی بسته با ضخامت دیواره یکنواخت می‌سازد."
        ),

        // Assembly
        QuizQuestion(
            id = "q11",
            categoryId = "cat_assembly",
            topicTag = "First Component",
            questionFa = "در شروع یک فایل Assembly جدید، چرا بهتر است اولین قطعه (شاسی) به صورت Fixed در مبدا قرار گیرد؟",
            options = listOf(
                "تا حجم فایل کاهش یابد",
                "تا به عنوان تکیه‌گاه مرجع، کل مونتاژ در فضا سرگردان نماند",
                "تا بتوان روی آن Fillet زد",
                "تا رنگ آن آبی شود"
            ),
            correctIndex = 1,
            explanationFa = "تثبیت قطعه پایه (f) مبنای مختصات مونتاژ و تراز شدن با صفحات اصلی Assembly را تضمین می‌کند."
        ),
        QuizQuestion(
            id = "q12",
            categoryId = "cat_assembly",
            topicTag = "Mechanical Mates",
            questionFa = "برای شبیه‌سازی نسبت چرخش واقعی دو چرخ‌دنده درگیر در Assembly کدام Mate استفاده می‌شود؟",
            options = listOf("Parallel Mate", "Gear Mate", "Width Mate", "Lock Mate"),
            correctIndex = 1,
            explanationFa = "Gear Mate از بخش Mechanical Mates سرعت زاویه‌ای دو محور را با نسبت تعداد دندانه به هم متصل می‌کند."
        ),
        QuizQuestion(
            id = "q13",
            categoryId = "cat_assembly",
            topicTag = "Width Mate",
            questionFa = "کدام قید پیشرفته یک پین یا بلوک را دقیقاً در وسط فاصله بین دو دیواره قرار می‌دهد؟",
            options = listOf("Tangent Mate", "Width Mate", "Cam Mate", "Distance Mate"),
            correctIndex = 1,
            explanationFa = "Width Mate قطعه داخلی را بدون نیاز به محاسبه دستی فاصله، در مرکز دو صفحه مرجع قرار می‌دهد."
        ),
        QuizQuestion(
            id = "q14",
            categoryId = "cat_assembly",
            topicTag = "Interference Detection",
            questionFa = "در ابزار Interference Detection فعال کردن گزینه 'Treat coincidence as interference' چه نتیجه‌ای دارد؟",
            options = listOf(
                "تماس سطح-به-سطح صفر را هم به عنوان برخورد گزارش می‌کند",
                "تمام تداخل‌ها را پاک می‌کند",
                "فقط پیچ‌ها را بررسی می‌کند",
                "نمای انفجاری می‌سازد"
            ),
            correctIndex = 0,
            explanationFa = "با این گزینه حتی قطعاتی که دقیقاً مماس یا هم‌سطح هستند به عنوان تداخل نمایش داده می‌شوند."
        ),
        QuizQuestion(
            id = "q15",
            categoryId = "cat_assembly",
            topicTag = "File Reference",
            questionFa = "فایل SLDASM شامل چه داده‌ای است؟",
            options = listOf(
                "کپی مستقل تمام مدل‌های سه‌بعدی داخل خود",
                "فهرست ارجاع به فایل‌های SLDPRT و اطلاعات موقعیت و Mate ها",
                "فقط تصاویر رندر شده",
                "فقط مش مثلثی STL"
            ),
            correctIndex = 1,
            explanationFa = "فایل مونتاژ به فایل‌های قطعه (SLDPRT) لینک است و نباید بدون آن‌ها یا بدون Pack and Go جابه‌جا شود."
        ),

        // Drawing & Industrial & Simulation
        QuizQuestion(
            id = "q16",
            categoryId = "cat_drawing_ind",
            topicTag = "Drawing Views",
            questionFa = "برای نمایش بزرگ‌تر یک گوشه کوچک و پرجزئیات از نقشه مهندسی از کدام نما استفاده می‌شود؟",
            options = listOf("Section View", "Detail View", "Broken-out Section", "Alternate Position"),
            correctIndex = 1,
            explanationFa = "Detail View با رسم یک دایره دور ناحیه هدف، نمای بزرگ‌نمایی‌شده با مقیاس بالاتر ایجاد می‌کند."
        ),
        QuizQuestion(
            id = "q17",
            categoryId = "cat_drawing_ind",
            topicTag = "Sheet Metal",
            questionFa = "پارامتر K-Factor در طراحی ورق‌کاری بیانگر چیست؟",
            options = listOf(
                "قیمت ورق بر حسب کیلوگرم",
                "نسبت فاصله تار خنثی از سطح داخلی خم به کل ضخامت ورق",
                "تعداد سوراخ‌های ورق",
                "سرعت برش دستگاه لیزر"
            ),
            correctIndex = 1,
            explanationFa = "K-Factor تعیین می‌کند تار خنثی در زمان خم شدن ورق در چه عمقی بدون تغییر طول باقی می‌ماند."
        ),
        QuizQuestion(
            id = "q18",
            categoryId = "cat_drawing_ind",
            topicTag = "GD&T",
            questionFa = "در کدام یک از نمادهای GD&T نیاز به تعریف Datum (مرجع) وجود ندارد؟",
            options = listOf("Perpendicularity (عمود بودن)", "Flatness (تختی)", "Concentricity (هم‌مرکزی)", "Runout (لنگی)"),
            correctIndex = 1,
            explanationFa = "تلرانس‌های فرم مثل Flatness و Straightness و Circularity به خود ویژگی مربوطند و نیازی به Datum ندارند."
        ),
        QuizQuestion(
            id = "q19",
            categoryId = "cat_drawing_ind",
            topicTag = "Simulation FEA",
            questionFa = "اگر ضریب اطمینان (Factor of Safety) در تحلیل استاتیکی برابر 0.75 محاسبه شود، معنای آن چیست؟",
            options = listOf(
                "قطعه با حاشیه ایمنی بالا کار می‌کند",
                "تنش ایجادشده از تنش تسلیم ماده بیشتر است و قطعه تسلیم می‌شود",
                "وزن قطعه 75 درصد کم شده است",
                "تحلیل با موفقیت بهینه شده است"
            ),
            correctIndex = 1,
            explanationFa = "ضریب اطمینان کمتر از 1 نشان‌دهنده عبور تنش Von Mises از حد مجاز تسلیم ماده است."
        ),
        QuizQuestion(
            id = "q20",
            categoryId = "cat_drawing_ind",
            topicTag = "CAD Exchange",
            questionFa = "برای ارسال یک قطعه جهت ماشین‌کاری CNC بدون در اختیار داشتن نسخه دقیق SolidWorks کارگاه، کدام فرمت استانداردترین انتخاب است؟",
            options = listOf("STL", "STEP (.stp / .step)", "JPG", "SLDDRW"),
            correctIndex = 1,
            explanationFa = "فرمت STEP هندسه دقیق تحلیلی (NURBS/B-Rep) را بدون افت کیفیت مثلثی بین تمام نرم‌افزارهای CAD/CAM منتقل می‌کند."
        )
    )

    fun questionsForCategory(categoryId: String): List<QuizQuestion> {
        return if (categoryId == "cat_cswa_challenge") {
            questions.shuffled().take(10)
        } else {
            questions.filter { it.categoryId == categoryId }
        }
    }
}
