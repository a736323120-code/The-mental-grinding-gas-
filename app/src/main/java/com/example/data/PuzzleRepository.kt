package com.example.data

import com.example.model.Difficulty
import com.example.model.Puzzle
import com.example.model.PuzzleType

object PuzzleRepository {
    val puzzles: List<Puzzle> = listOf(
        // --- EASY LEVEL ---
        Puzzle(
            id = 1,
            title = "تسلسل الأرقام البسيط",
            type = PuzzleType.MATH,
            difficulty = Difficulty.EASY,
            question = "ما هو الرقم التالي في النمط: 2, 4, 6, 8, ...؟",
            options = listOf("9", "10", "12", "14"),
            correctAnswer = "10",
            hints = listOf(
                "لاحظ الفرق الثابت بين كل رقمين متتاليين.",
                "كل رقم يزيد عن الرقم الذي قبله بمقدار 2."
            ),
            explanation = "النمط يعتمد على إضافة 2 في كل خطوة: 8 + 2 = 10."
        ),
        Puzzle(
            id = 2,
            title = "لغز الفواكه",
            type = PuzzleType.LOGIC,
            difficulty = Difficulty.EASY,
            question = "إذا كانت تفاحة + تفاحة = 10، وتفاحة + موزتين = 8، فكم تساوي الموزة الواحدة؟",
            options = listOf("1", "1.5", "2", "3"),
            correctAnswer = "1.5",
            hints = listOf(
                "أوجد قيمة التفاحة أولاً من المعادلة الأولى.",
                "تفاحة واحدة = 10 ÷ 2 = 5. عوض في المعادلة الثانية."
            ),
            explanation = "التفاحة = 5. إذن 5 + موزتين = 8، يعني موزتين = 3، والموزة الواحدة 1.5."
        ),
        Puzzle(
            id = 3,
            title = "لغز الأيام والأسابيع",
            type = PuzzleType.MATH,
            difficulty = Difficulty.EASY,
            question = "كم يومًا يوجد في 3 أسابيع؟",
            options = listOf("14", "21", "28", "7"),
            correctAnswer = "21",
            hints = listOf(
                "الأسبوع الواحد يحتوي على 7 أيام.",
                "اضرب عدد أيام الأسبوع في 3."
            ),
            explanation = "3 أسابيع × 7 أيام = 21 يومًا."
        ),
        Puzzle(
            id = 4,
            title = "معنى الكلمة الضائعة",
            type = PuzzleType.WORD,
            difficulty = Difficulty.EASY,
            question = "ما هو ضد كلمة 'شجاعة'؟",
            options = listOf("قوة", "جبن", "سرعة", "ذكاء"),
            correctAnswer = "جبن",
            hints = listOf(
                "صفة تعبر عن الخوف والتردد عند المواجهة.",
                "تبدأ بحرف الجيم."
            ),
            explanation = "ضد الشجاعة هو الجبن والخوف."
        ),
        Puzzle(
            id = 5,
            title = "الأشكال الهندسية",
            type = PuzzleType.PATTERN,
            difficulty = Difficulty.EASY,
            question = "كم عدد أضلع الشكل السداسي المنتظم؟",
            options = listOf("4", "5", "6", "8"),
            correctAnswer = "6",
            hints = listOf(
                "اسم الشكل يعبر عن عدد أضلعه وزواياه.",
                "شكل خماسي له 5، فماذا عن السداسي؟"
            ),
            explanation = "الشكل السداسي له 6 أضلع و6 زوايا."
        ),
        Puzzle(
            id = 6,
            title = "لغز العمر العائلي",
            type = PuzzleType.LOGIC,
            difficulty = Difficulty.EASY,
            question = "أب عمره 30 سنة وابنه عمره 5 سنوات، بعد كم سنة يصبح عمر الأب ضعف عمر ابنه؟",
            options = listOf("15", "20", "25", "30"),
            correctAnswer = "20",
            hints = listOf(
                "جرب خيارات الإجابة أو افترض س سنة.",
                "بعد 20 سنة: الأب 50 والابن 25 (50 ضعف 25)."
            ),
            explanation = "بعد 20 سنة يصبح عمر الأب 50 وعمر الابن 25، وهو النصف (الضعف)."
        ),
        Puzzle(
            id = 7,
            title = "لغز الساعة الزمنية",
            type = PuzzleType.MATH,
            difficulty = Difficulty.EASY,
            question = "كم دقيقة في ساعة ونصف؟",
            options = listOf("60", "75", "90", "100"),
            correctAnswer = "90",
            hints = listOf(
                "الساعة الواحدة فيها 60 دقيقة.",
                "نصف الساعة فيه 30 دقيقة."
            ),
            explanation = "60 + 30 = 90 دقيقة."
        ),
        Puzzle(
            id = 8,
            title = "تركيب الحروف",
            type = PuzzleType.WORD,
            difficulty = Difficulty.EASY,
            question = "رتب الحروف التالية لتكون حيوانًا مفترساً: (د، أ، س، أ)",
            options = listOf("أسد", "أَسَد", "دأس", "أدسا"),
            correctAnswer = "أسد",
            hints = listOf(
                "يسمى ملك الغابة.",
                "يبدأ بحرف الألف."
            ),
            explanation = "الحروف (أ، س، د) تكون كلمة 'أسد'."
        ),
        Puzzle(
            id = 9,
            title = "النمط العددي المتصاعد",
            type = PuzzleType.MATH,
            difficulty = Difficulty.EASY,
            question = "ما هو الرقم المفقود في السلسلة: 5, 10, 15, __, 25؟",
            options = listOf("18", "20", "22", "24"),
            correctAnswer = "20",
            hints = listOf(
                "الزيادة ثابتة بمقدار 5 في كل مرة.",
                "15 + 5 = ؟"
            ),
            explanation = "النمط يزيد 5 في كل خطوة، إذن 15 + 5 = 20."
        ),
        Puzzle(
            id = 10,
            title = "الألغاز الكلاسيكية",
            type = PuzzleType.LOGIC,
            difficulty = Difficulty.EASY,
            question = "ما هو الشيء الذي كلما أخذت منه كبر وكلما وضعت فيه صغر؟",
            options = listOf("الحفرة", "الجبل", "البحر", "الصندوق"),
            correctAnswer = "الحفرة",
            hints = listOf(
                "توجد في الأرض عندما تحفرها.",
                "كلما أخرجت منها ترابًا اتسعت."
            ),
            explanation = "الحفرة كلما حفرت وأخذت منها ترابًا تكبر وتتوسع."
        ),

        // --- MEDIUM LEVEL ---
        Puzzle(
            id = 11,
            title = "المعادلة المفقودة",
            type = PuzzleType.MATH,
            difficulty = Difficulty.MEDIUM,
            question = "إذا كان: 3 + 3 = 33، 4 + 4 = 44، فكم يكون: 6 + 6؟",
            options = listOf("60", "66", "72", "36"),
            correctAnswer = "66",
            hints = listOf(
                "العملية ليست جمعًا رياضيًا تقليديًا.",
                "العملية عبارة عن وضع الرقمين بجانب بعضهما."
            ),
            explanation = "النمط يضع الرقمين بجانب بعضهما (تلاصق الأرقام)، لذا 6 + 6 = 66."
        ),
        Puzzle(
            id = 12,
            title = "لغز القطارات",
            type = PuzzleType.LOGIC,
            difficulty = Difficulty.MEDIUM,
            question = "قطار يتجه من الشمال إلى الجنوب بسرعة 100 كم/ساعة واتجاه الرياح شرقي بقوة 20 كم/ساعة، إلى أين يتجه الدخان الصادر من القطار؟",
            options = listOf("إلى الشمال", "إلى الجنوب", "إلى الشرق", "القطار الكهربائي ليس له دخان"),
            correctAnswer = "القطار الكهربائي ليس له دخان",
            hints = listOf(
                "اقرأ السؤال بدقة متناهية ولا تنخدع بالسرعات.",
                "ما نوع القطار المذكور في السؤال؟"
            ),
            explanation = "القطار المذكور هو قطار كهربائي، وبالتالي ليس له دخان أصلاً!"
        ),
        Puzzle(
            id = 13,
            title = "الألغاز اللغوية",
            type = PuzzleType.WORD,
            difficulty = Difficulty.MEDIUM,
            question = "ما هو الشيء الذي يكتب ولا يقرأ؟",
            options = listOf("القلم", "الكتاب", "الورقة", "السبورة"),
            correctAnswer = "القلم",
            hints = listOf(
                "هو الأداة التي نستخدمها للكتابة.",
                "لا يمتلك عيونًا ليقرأ."
            ),
            explanation = "القلم هو الأداة التي تكتب ولا تقرأ بنفسها."
        ),
        Puzzle(
            id = 14,
            title = "النمط المعقد",
            type = PuzzleType.PATTERN,
            difficulty = Difficulty.MEDIUM,
            question = "ما هو الرقم التالي في النمط: 1, 4, 9, 16, 25, __؟",
            options = listOf("30", "35", "36", "49"),
            correctAnswer = "36",
            hints = listOf(
                "لاحظ أن الأرقام هي مربعات أعداد صحيحة (1×1، 2×2...).",
                "العدد السادس هو 6 × 6."
            ),
            explanation = "الأرقام هي مربعات الأعداد (1², 2², 3², 4², 5², 6²)، إذن 6 × 6 = 36."
        ),
        Puzzle(
            id = 15,
            title = "لغز الأعمار الذكي",
            type = PuzzleType.MATH,
            difficulty = Difficulty.MEDIUM,
            question = "عمر الأب وابنه معًا 50 سنة. إذا كان عمر الأب 4 أضعاف عمر ابنه، فكم عمر الابن؟",
            options = listOf("8", "10", "12", "15"),
            correctAnswer = "10",
            hints = listOf(
                "افترض عمر الابن (س)، إذن عمر الأب (4س).",
                "س + 4س = 50 ➔ 5س = 50."
            ),
            explanation = "بما أن 5س = 50، إذن س = 10 (عمر الابن)، وعمر الأب 40."
        ),
        Puzzle(
            id = 16,
            title = "لغز البطاريات",
            type = PuzzleType.LOGIC,
            difficulty = Difficulty.MEDIUM,
            question = "إذا كانت 3 بطاريات تستغرق 3 دقائق لتشغيل 3 ألعاب، فكم تستغرق 100 بطارية لتشغيل 100 لعبة في نفس الوقت؟",
            options = listOf("100 دقيقة", "3 دقائق", "30 دقيقة", "1 دقيقة"),
            correctAnswer = "3 دقائق",
            hints = listOf(
                "كل لعبة تحتاج إلى بطاريتها الخاصة وتعمل بالتزامن.",
                "الوقت اللازم لتشغيل البطاريات لا يتغير بزيادة عدد الألعاب."
            ),
            explanation = "البطاريات تعمل في نفس الوقت، إذن الوقت اللازم يظل 3 دقائق."
        ),
        Puzzle(
            id = 17,
            title = "تحدي الحروف والمرادفات",
            type = PuzzleType.WORD,
            difficulty = Difficulty.MEDIUM,
            question = "ما هي المدينة التي أطلق عليها لقب 'أم القرى'؟",
            options = listOf("المدينة المنورة", "مكة المكرمة", "القدس", "القاهرة"),
            correctAnswer = "مكة المكرمة",
            hints = listOf(
                "تقع في المملكة العربية السعودية.",
                "تضم الكعبة المشرفة."
            ),
            explanation = "مكة المكرمة تُعرف تاريخياً ودينياً بأنها 'أم القرى'."
        ),
        Puzzle(
            id = 18,
            title = "اللغز الهندسي",
            type = PuzzleType.PATTERN,
            difficulty = Difficulty.MEDIUM,
            question = "كم مثلثًا يوجد في نجمة خماسية منتظمة (بها خطوط داخلية متقاطعة)؟",
            options = listOf("5", "10", "25", "35"),
            correctAnswer = "35",
            hints = listOf(
                "المسألة تتطلب حساب المثلثات الصغيرة والكبيرة والمتداخلة بدقة.",
                "العدد أكبر من 20."
            ),
            explanation = "النجمة الخماسية المتداخلة تحتوي على 35 مثلثاً بمختلف الأحجام والزوايا."
        ),
        Puzzle(
            id = 19,
            title = "لغز الوزن والميزان",
            type = PuzzleType.MATH,
            difficulty = Difficulty.MEDIUM,
            question = "إذا كانت زجاجة بحجمها وغطائها تزن 1.1 كجم، وكان وزن الزجاجة وحدها يزيد عن الغطاء بمقدار 1 كجم، فكم وزن الغطاء؟",
            options = listOf("0.05 كجم", "0.1 كجم", "0.2 كجم", "0.5 كجم"),
            correctAnswer = "0.05 كجم",
            hints = listOf(
                "الزجاجة + الغطاء = 1.1",
                "الزجاجة - الغطاء = 1.0 (إذن الزجاجة 1.05 والغطاء 0.05)."
            ),
            explanation = "وزن الزجاجة = 1.05 كجم ووزن الغطاء = 0.05 كجم (المجموع 1.1 والفرق 1.0)."
        ),
        Puzzle(
            id = 20,
            title = "سر الحرف الناقص",
            type = PuzzleType.WORD,
            difficulty = Difficulty.MEDIUM,
            question = "ما هو الحيوان الذي ينتمي إلى الثدييات ويستطيع الطيران بشكل كامل؟",
            options = listOf("النعامة", "البطريق", "الخفاش", "السنجاب الطائر"),
            correctAnswer = "الخفاش",
            hints = listOf(
                "هو الحيوان الوحيد من الثدييات الذي يطير حقيقةً.",
                "ينشط ليلاً ويعتمد على صدى الصوت."
            ),
            explanation = "الخفاش (الوطواط) هو الثديي الوحيد القادر على الطيران الحقيقي."
        ),

        // --- HARD LEVEL ---
        Puzzle(
            id = 21,
            title = "لغز آينشتاين المصغر",
            type = PuzzleType.LOGIC,
            difficulty = Difficulty.HARD,
            question = "ثلاثة أشخاص في غرفة: أحمد يرتدي قبعة حمراء، خالد يرتدي قبعة زرقاء، وسعيد يرتدي قبعة صفراء. من ارتدى القبعة التي تبدأ بحرف الخاء؟",
            options = listOf("أحمد", "خالد", "سعيد", "لا أحد"),
            correctAnswer = "خالد",
            hints = listOf(
                "انظر إلى الأسماء المذكورة واللون المرتبط بكل شخص.",
                "خالد يبدأ بحرف الخاء وقبعته زرقاء."
            ),
            explanation = "خالد هو من يبدأ اسمه بحرف الخاء."
        ),
        Puzzle(
            id = 22,
            title = "الرياضيات المتقدمة",
            type = PuzzleType.MATH,
            difficulty = Difficulty.HARD,
            question = "ما هو العدد الذي إذا ضربته في نفسه ثم أضفت إليه 5، كان الناتج 30؟",
            options = listOf("3", "4", "5", "6"),
            correctAnswer = "5",
            hints = listOf(
                "س² + 5 = 30 ➔ س² = 25.",
                "ما هو العدد الذي مربعه 25؟"
            ),
            explanation = "5 × 5 = 25، و 25 + 5 = 30."
        ),
        Puzzle(
            id = 23,
            title = "لغز الأقفال والمفاتيح",
            type = PuzzleType.LOGIC,
            difficulty = Difficulty.HARD,
            question = "لديك 3 أقفال و3 مفاتيح مطابقة لها عشوائية الترتيب. ما هو أقل عدد محاولات لتجربة المفاتيح وضمان مطابقتها جميعاً؟",
            options = listOf("3", "2", "4", "1"),
            correctAnswer = "2",
            hints = listOf(
                "في أسوأ الاحتمالات، كم مفتاحاً ستجربه للقفل الأول والثاني؟",
                "إذا جربت مفتاحين ووجدت خطأهما، الثالث ينطبق تلقائياً دون تجربة."
            ),
            explanation = "أقصى عدد محاولات هو تجربتان (الثالث ينطبق تلقائياً في أسوأ الاحتمالات)."
        ),
        Puzzle(
            id = 24,
            title = "متسلسلة فيبوناتشي",
            type = PuzzleType.PATTERN,
            difficulty = Difficulty.HARD,
            question = "أكمل المتسلسلة الشهيرة: 1, 1, 2, 3, 5, 8, 13, __؟",
            options = listOf("18", "20", "21", "24"),
            correctAnswer = "21",
            hints = listOf(
                "كل رقم هو مجموع الرقمين السابقين مباشرة.",
                "اجمع 8 + 13."
            ),
            explanation = "متسلسلة فيبوناتشي: 8 + 13 = 21."
        ),
        Puzzle(
            id = 25,
            title = "لغز التوقيت والظل",
            type = PuzzleType.LOGIC,
            difficulty = Difficulty.HARD,
            question = "متى يكون طول ظلك أطول ما يمكن خلال اليوم؟",
            options = listOf("وقت الظهيرة", "عند الشروق والغروب", "منتصف الليل", "بعد الظهر بساعة"),
            correctAnswer = "عند الشروق والغروب",
            hints = listOf(
                "تكون الشمس في أدنى نقطة لها في السماء.",
                "زاوية سقوط أشعة الشمس تكون مائلة جداً."
            ),
            explanation = "عند الشروق والغروب تكون الشمس أفقية تماماً مما يعطي أطول ظل."
        ),
        Puzzle(
            id = 26,
            title = "حساب السرعة والمسافة",
            type = PuzzleType.MATH,
            difficulty = Difficulty.HARD,
            question = "سيارة تسير بسرعة 60 كم/ساعة لمسافة 180 كم، ثم تعود بنفس المسافة بسرعة 90 كم/ساعة. ما هو متوسط السرعة لكامل الرحلة؟",
            options = listOf("72 كم/س", "75 كم/س", "70 كم/س", "80 كم/س"),
            correctAnswer = "72 كم/س",
            hints = listOf(
                "متوسط السرعة = المسافة الكلية ÷ الزمن الكلي.",
                "الزمن ذهابًا = 3 ساعات، وإيابًا = ساعتان."
            ),
            explanation = "المسافة الكلية 360 كم ÷ الزمن الكلي 5 ساعات = 72 كم/س."
        ),
        Puzzle(
            id = 27,
            title = "التشفير الذكي",
            type = PuzzleType.WORD,
            difficulty = Difficulty.HARD,
            question = "إذا كانت كلمة 'قلم' تُكتب 'رمن'، فكيف تُكتب كلمة 'كتب' بنفس قاعدة الإزاحة؟",
            options = listOf("لغد", "محت", "نحج", "دثج"),
            correctAnswer = "لغد",
            hints = listOf(
                "كل حرف تم إزاحته خطوتين إلى الأمام في الأبجدية.",
                "ق (ر)، ل (م)، م (ن). طبق على ك، ت، ب."
            ),
            explanation = "إزاحة كل حرف بحرفين للأمام: ك ➔ ل، ت ➔ غ، ب ➔ د (كلمة 'لغد')."
        ),
        Puzzle(
            id = 28,
            title = "لغز الأعمار والسنوات",
            type = PuzzleType.LOGIC,
            difficulty = Difficulty.HARD,
            question = "أب يقل عمره عن مجموع أعمار أبنائه الثلاثة بـ 4 سنوات. إذا كان عمر الأب الآن 40 سنة، فبعد كم سنة يتساوى عمر الأب مع مجموع أعمارهم؟",
            options = listOf("بعد سنتين", "بعد 4 سنوات", "بعد 6 سنوات", "لا يتساوون أبداً"),
            correctAnswer = "بعد سنتين",
            hints = listOf(
                "مجموع أعمار الأبناء الآن = 40 + 4 = 44.",
                "في كل سنة يمرها الزمن، يزيد عمر الأب سنة واحدة، بينما مجموع أبنائه الثلاثة يزيد 3 سنوات!"
            ),
            explanation = "الفرق الحالي 4 سنوات والزيادة في الفجوة سنتان سنوياً، إذن بعد سنتين يتساوى العمران تماماً."
        ),
        Puzzle(
            id = 29,
            title = "الألغاز المنطقية المتقدمة",
            type = PuzzleType.LOGIC,
            difficulty = Difficulty.HARD,
            question = "أنت تملك صندوقين؛ الأول يحتوي على ذهب والثاني فارغ، وأمامك حارسان أحدهما صادق دائماً والآخر كاذب دائماً. ما هو السؤال الوحيد الذي تسأله لأحدهما لتعرف صندوق الذهب؟",
            options = listOf(
                "هل هذا الصندوق فيه ذهب؟",
                "لو سألت الحارس الآخر، ماذا سيقول عن هذا الصندوق؟",
                "هل أنت صادق؟",
                "أي صندوق أختاره؟"
            ),
            correctAnswer = "لو سألت الحارس الآخر، ماذا سيقول عن هذا الصندوق؟",
            hints = listOf(
                "هذا لغز كلاسيكي شهير في المنطق (لغز الحارسين).",
                "السؤال المركب يجبر الكاذب والصادق على إعطاء نفس الإجابة المعاكسة للحقيقة."
            ),
            explanation = "باستخدام هذا السؤال المعكوس، ستعرف الإجابة الصحيحة وتتجنب فخ الكذب."
        ),
        Puzzle(
            id = 30,
            title = "التفكير الجانبي العميق",
            type = PuzzleType.LOGIC,
            difficulty = Difficulty.HARD,
            question = "رجل ولد عام 1950 وتوفي عام 2020 وهو في عمر 50 سنة! كيف حدث ذلك؟",
            options = listOf(
                "خطأ في العداد",
                "ولد في تقويم ميلادي مختلف",
                "كان يعيش في مستشفى المجانين",
                "كان مولوداً في العام 1950 قبل الميلاد (ق.م)"
            ),
            correctAnswer = "كان مولوداً في العام 1950 قبل الميلاد (ق.م)",
            hints = listOf(
                "فكر في التاريخ البشري والتقويم القديم.",
                "في عصر قبل الميلاد، التواريخ تتناقص كلما تقدمنا نحو الصفر."
            ),
            explanation = "لأنه وُلد في سنة 1950 قبل الميلاد وتوفي عام 2020 قبل الميلاد، فعمره يتناقص تصاعدياً حتى وصل للصفر."
        ),

        // --- EXPERT LEVEL ---
        Puzzle(
            id = 31,
            title = "لغز الخبير الرياضي",
            type = PuzzleType.MATH,
            difficulty = Difficulty.EXPERT,
            question = "ما هو باقي قسمة 2 مرفوعة للقوة 100 على 7؟",
            options = listOf("1", "2", "4", "6"),
            correctAnswer = "2",
            hints = listOf(
                "ابحث عن النمط في قوى العدد 2 عند قسمتها على 7.",
                "2¹=2، 2²=4، 2³=8 (باقي 1)، 2⁴=16 (باقي 2). النمط يتكرر كل 3."
            ),
            explanation = "بما أن النمط يتكرر كل 3 أسس، و100 تقبل القسمة على 3 مع باقي 1، إذن الباقي هو 2."
        ),
        Puzzle(
            id = 32,
            title = "لغز الجداول والرموز",
            type = PuzzleType.LOGIC,
            difficulty = Difficulty.EXPERT,
            question = "إذا كان رمز المربع = 4، و المثلث = 3، والدائرة = 2، فكم يساوي حاصل ضرب (المربع + المثلث) × (المثلث - الدائرة)؟",
            options = listOf("5", "7", "14", "35"),
            correctAnswer = "7",
            hints = listOf(
                "احسب ما بين القوسين أولاً: (4 + 3) و (3 - 2).",
                "اضرب الناتجين ببعضهما."
            ),
            explanation = "(4 + 3) = 7، و (3 - 2) = 1، إذن 7 × 1 = 7."
        ),
        Puzzle(
            id = 33,
            title = "خوارزمية الأكواد السرية",
            type = PuzzleType.WORD,
            difficulty = Difficulty.EXPERT,
            question = "فك الشفرة التالية: 'ب ج ح' تعني 'أ ب ج'. فماذا تعني شفرة 'س ش ص'؟",
            options = listOf("ز س ش", "ش ص ض", "س ش ص", "أ ب ج"),
            correctAnswer = "ز س ش",
            hints = listOf(
                "كل حرف تم استبداله بالحرف الذي يسبقه مباشرة في الأبجدية.",
                "ب (أ)، ج (ب)، ح (ج)."
            ),
            explanation = "كل حرف يرجع خطوة للخلف: س ➔ ز، ش ➔ س، ص ➔ ش (الكلمة هي 'ز س ش')."
        ),
        Puzzle(
            id = 34,
            title = "لغز الأوزان المستحيلة",
            type = PuzzleType.MATH,
            difficulty = Difficulty.EXPERT,
            question = "لديك 4 كرات بأحجام متساوية وأوزان مختلفة تماماً. ما هو أقل عدد من وزنات الميزان ذي الكفتين لترتيب الكرات الأربع من الأثقل للأخف تماماً؟",
            options = listOf("3 وزنات", "4 وزنات", "5 وزنات", "6 وزنات"),
            correctAnswer = "5 وزنات",
            hints = listOf(
                "الاحتمالات الكلية لترتيب 4 عناصر هي 4! = 24 احتمالاً.",
                "كل وزنة تعطي معلومات تقسم الاحتمالات."
            ),
            explanation = "رياضياً، لترتيب 4 عناصر بدقة بالوزن في أسوأ الاحتمالات، تتطلب الخوارزمية المثلى 5 وزنات."
        ),
        Puzzle(
            id = 35,
            title = "لغز البركة والزنابق",
            type = PuzzleType.LOGIC,
            difficulty = Difficulty.EXPERT,
            question = "زنبقة ماء تتكاثر وتتضاعف مساحتها في البركة كل يوم. إذا كانت تغطي نصف البركة في اليوم الـ 29، فمتى تغطي البركة بالكامل؟",
            options = listOf("اليوم 30", "اليوم 58", "اليوم 31", "اليوم 60"),
            correctAnswer = "اليوم 30",
            hints = listOf(
                "الزنابق تتضاعف كل يوم.",
                "إذا كانت تغطي النصف في اليوم 29، فماذا يحدث في اليوم التالي؟"
            ),
            explanation = "في اليوم التالي (اليوم 30) تتضاعف المساحة فتغطي البركة بأكملها."
        )
    )
}
