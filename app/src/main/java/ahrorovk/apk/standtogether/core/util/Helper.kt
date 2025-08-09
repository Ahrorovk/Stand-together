package ahrorovk.apk.standtogether.core.util

import ahrorovk.apk.standtogether.R
import ahrorovk.apk.standtogether.core.util.models.OrganizationModel
import ahrorovk.apk.standtogether.core.util.models.OrganizationPoints
import ahrorovk.apk.standtogether.core.util.models.PostModel

fun doesScreenHaveBottomBar(currentScreen: String) =
    currentScreen != Routes.StartScreen.route &&
            currentScreen != Routes.AgeScreen.route


fun Int.ageToId(): Int {
    return when (this) {
        in 12..15 -> 0
        in 16..18 -> 1
        in 19..25 -> 2
        in 26..70 -> 3
        else -> 0
    }
}

fun doesScreenHavePopBack(currentScreen: String): Boolean {
    return currentScreen != Routes.MainScreen.route &&
            currentScreen != Routes.SettingsScreen.route &&
            currentScreen != Routes.TestScreen.route
}

fun doesScreenHaveTopBar(currentScreen: String): Boolean {
    return currentScreen != Routes.StartScreen.route &&
            currentScreen != Routes.AgeScreen.route
}

fun getScoreTitle(currentScreen: String): Boolean {
    return currentScreen == Routes.DetailTestScreen.route
}


fun getTopBarTitle(language: String, currentScreen: String): String {
    return when (currentScreen) {
        Routes.MainScreen.route -> if (language == "tg") "Асосӣ" else "Главная"
        Routes.TestScreen.route -> if (language == "tg") "Санҷишҳо" else "Тесты"
        Routes.SettingsScreen.route -> if (language == "tg") "Танзимот" else "Настройки"
        else -> ""
    }
}

fun Int.selectGenderInfo(): String {
    return when (this) {
        0 -> Gender().zero()
        1 -> Gender().one()
        2 -> Gender().two()
        3 -> Gender().three()
        else -> Gender().zero()
    }
}

fun Int.selectInfo(tag: String, language: String = "tg"): String {
    return when (tag) {
        "rights" -> when (this) {
            0 -> ReproductiveRights().zero()
            1 -> ReproductiveRights().one()
            2 -> ReproductiveRights().two()
            3 -> ReproductiveRights().three()
            else -> ReproductiveRights().zero()
        }

        "gender" -> when (this) {
            0 -> Gender().zero()
            1 -> Gender().one()
            2 -> Gender().two()
            3 -> Gender().three()
            else -> Gender().zero()
        }

        "stereotypes" -> when (this) {
            0 -> Stereotype().zero()
            1 -> Stereotype().one()
            2 -> Stereotype().two()
            3 -> Stereotype().three()
            else -> Stereotype().zero()
        }

        "ecology" -> when (this) {
            else -> if (language == "tg") Ecology().firstTj() else Ecology().first()
        }

        "advices" -> when (this) {
            else -> if (language == "tg") Ecology().secondTj() else Ecology().second()
        }

        else -> ""
    }
}

enum class Posts {
    ecology,
    advices
}

val listOfPosts = listOf(
    PostModel("Экологические проблемы Таджикистана", Posts.ecology.name, R.drawable.indexa),
    PostModel("Советы и Рекомендации", Posts.advices.name, R.drawable.photos),
)
val listOfTjPosts = listOf(
    PostModel("Мушкилоти экологии Тоҷикистон", Posts.ecology.name, R.drawable.indexa),
    PostModel("Маслиҳатҳо ва Ҳилаҳо", Posts.advices.name, R.drawable.photos),
)
val ecologyTjOrganizations = listOf(
    OrganizationModel(
        "National Geographic",
        description = "Этот журнал известен своими качественными статьями о природе, науке и экологии. Они также предоставляют обновления новостей на своем веб-сайте.",
        points = listOf(
            OrganizationPoints(
                "",
                "",
                "",
                "https://www.nationalgeographic.com/magazine"
            )
        )
    ),
    OrganizationModel(
        "BBC Environment News",
        description = "BBC предоставляет широкий охват экологических новостей из разных частей мира.\n" +
                "The Guardian Environment Section: Этот британский издатель предоставляет широкий охват экологических проблем и новостей.",
        points = listOf(
            OrganizationPoints(
                "",
                "",
                "",
                "https://www.bbc.com/news/science_and_environment"
            )
        )
    ),
    OrganizationModel(
        "The Guardian Environment Section",
        description = "Этот британский издатель предоставляет широкий охват экологических проблем и новостей.",
        points = listOf(
            OrganizationPoints(
                "",
                "",
                "",
                "https://www.theguardian.com/uk/environment"
            )
        )
    ),
    OrganizationModel(
        "Environmental News Network",
        description = "Этот сайт специализируется на новостях и статьях об экологии и окружающей среде.",
        points = listOf(OrganizationPoints("", "", "", "https://www.enn.com/"))
    ),
    OrganizationModel(
        "SciDev.Net",
        description = " Основанный в 2001 году, SciDev.Net - это международная новостная организация, которая обеспечивает новости, мнения и анализ о том, как наука и технологии могут помочь в развитии мира, включая экологические аспекты.",
        points = listOf(OrganizationPoints("", "", "", "https://www.scidev.net/global/"))
    ),
)

val ecologyOrganizations = listOf(
    OrganizationModel(
        "National Geographic",
        description = " ин маҷалла бо мақолаҳои босифати худ дар бораи табиат, илм ва экология маълум аст. Онҳо инчунин дар вебсайти худ навсозиҳои ахборро пешниҳод мекунанд.",
        points = listOf(
            OrganizationPoints(
                "",
                "",
                "",
                "https://www.nationalgeographic.com/magazine"
            )
        )
    ),
    OrganizationModel(
        "BBC Environment News",
        description = " BBC фарогирии васеи ахбори экологиро аз қисматҳои гуногуни ҷаҳон таъмин мекунад.\n" +
                "The Guardian Environment Section: ин нашрияи бритониеӣ ба мушкилоти экологӣ ва хабарҳо дастрасии васеъ медиҳад.",
        points = listOf(
            OrganizationPoints(
                "",
                "",
                "",
                "https://www.bbc.com/news/science_and_environment"
            )
        )
    ),
    OrganizationModel(
        "The Guardian Environment Section",
        description = " ин ношири бритониеӣ фарогирии васеи мушкилот ва хабарҳои экологиро таъмин мекунад.",
        points = listOf(
            OrganizationPoints(
                "",
                "",
                "",
                "https://www.theguardian.com/uk/environment"
            )
        )
    ),
    OrganizationModel(
        "Environmental News Network",
        description = "ин сайт ба ахбор ва мақолаҳо дар бораи экология ва муҳити зист тахассус дорад.",
        points = listOf(OrganizationPoints("", "", "", "https://www.enn.com/"))
    ),
    OrganizationModel(
        "SciDev.Net",
        description = " Соли 2001 Таъсис ефтааст, SciDev.Net -ин як созмони байналмилалии хабарӣ мебошад, ки ахбор, андешаҳо ва таҳлилро дар бораи он, ки чӣ гуна илм ва технология метавонанд ба рушди ҷаҳон, аз ҷумла ҷанбаҳои экологӣ кӯмак расонанд, таъмин мекунад.",
        points = listOf(OrganizationPoints("", "", "", "https://www.scidev.net/global/"))
    ),
)
val organizations = listOf(
    OrganizationModel(
        "Комнаты региональных наблюдателей по предотвращению домашнего насилия в Республике Таджикистан",
        listOf(
            OrganizationPoints(
                "Шоҳмансур 2 к. Бӯстон, 1",
                "939223437",
                "",
                ""
            ),
            OrganizationPoints(
                "Фирдавсӣ 1 к. Н. Қарабаев 44",
                "988508088",
                "",
                ""
            ),
        ),
        "Душанбе"
    ),
    OrganizationModel(
        "Отделы по работе с женщинами и семьей",
        listOf(
            OrganizationPoints(
                "Дастгоҳи марказӣ",
                "2271031",
                "",
                ""
            ),
            OrganizationPoints(
                "Н. И. Сомонӣ",
                "917141402",
                "",
                ""
            ),
        ),
        "Душанбе"
    ),
    OrganizationModel(
        "Общественные организации в сфере профилактики домашнего насилия",
        listOf(
            OrganizationPoints(
                "Маркази дастгирӣ “Фемида” х. Рӯдакӣ-137",
                "935016292",
                "Ftmida-tj@mail.ru",
                ""
            ),
            OrganizationPoints(
                "Маркази худшиносии занон",
                "935177756",
                "markazi.bonuvon.Dushanbe@gmail.com",
                ""
            ),
        ),
        "Душанбе"
    ),
    OrganizationModel(
        "Комнаты региональных наблюдателей по предотвращению домашнего насилия в Республике Таджикистан",
        listOf(
            OrganizationPoints(
                "ш. Худжанд, к.К. Хуҷандӣ-2",
                "921770004",
                "",
                ""
            ),
            OrganizationPoints(
                "ш. Исфара, ҷамоати деҳ. Ҷоркӯҳ, к. Сари бозор",
                "929493292",
                "",
                ""
            ),
        ),
        "Согдийская Область"
    ),
    OrganizationModel(
        "Общественные организации по направлению предотвращения насилия в семье",
        listOf(
            OrganizationPoints(
                "ТҶ гулрухсор ш. Хучанд н. Р. Набиев-111",
                "927804074",
                "info@guiruhsor.tj",
                ""
            ),
            OrganizationPoints(
                "ш. Исфара, ҷамоати деҳ. Ҷоркӯҳ, к. Сари бозор",
                "929493292",
                "",
                ""
            ),
        ),
        "Согдийская Область"
    ),
)