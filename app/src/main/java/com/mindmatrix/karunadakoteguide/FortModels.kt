package com.mindmatrix.karunadakoteguide

data class Landmark(
    val name: String,
    val subtitle: String,
    val x: Float,
    val y: Float,
    val storyEnglish: String,
    val storyKannada: String,
)

data class Fort(
    val id: String,
    val name: String,
    val location: String,
    val period: String,
    val description: String,
    val landmarks: List<Landmark>,
)

object FortRepository {
    val forts = listOf(
        Fort(
            id = "chitradurga",
            name = "Chitradurga Fort",
            location = "Chitradurga",
            period = "Nayaka dynasty stronghold",
            description = "Seven rings of stone walls, rainwater systems, secret paths, and stories of courage.",
            landmarks = listOf(
                Landmark(
                    name = "Onake Obavva Kindi",
                    subtitle = "Narrow watch passage",
                    x = 0.25f,
                    y = 0.35f,
                    storyEnglish = "Obavva guarded this passage with an onake, stopping enemy soldiers who tried to enter one by one.",
                    storyKannada = "ಒನಕೆ ಓಬವ್ವ ಈ ಸಣ್ಣ ದಾರಿಯನ್ನು ಕಾಪಾಡಿ, ಒಳನುಗ್ಗಲು ಬಂದ ಶತ್ರುಗಳನ್ನು ಧೈರ್ಯದಿಂದ ತಡೆದಳು.",
                ),
                Landmark(
                    name = "Hidimbeshwara Temple",
                    subtitle = "Temple inside the fort",
                    x = 0.65f,
                    y = 0.28f,
                    storyEnglish = "This temple shows how sacred spaces and military planning lived together inside the fort.",
                    storyKannada = "ಈ ದೇವಾಲಯ ಕೋಟೆಯೊಳಗೆ ಭಕ್ತಿ ಮತ್ತು ರಕ್ಷಣಾ ಯೋಜನೆ ಹೇಗೆ ಒಂದಾಗಿದ್ದವು ಎಂಬುದನ್ನು ತೋರಿಸುತ್ತದೆ.",
                ),
                Landmark(
                    name = "Akka Thangi Honda",
                    subtitle = "Twin water tanks",
                    x = 0.55f,
                    y = 0.70f,
                    storyEnglish = "These tanks stored precious rainwater and helped the fort survive long sieges.",
                    storyKannada = "ಈ ಜೋಡಿ ಹೊಂಡಗಳು ಮಳೆನೀರನ್ನು ಸಂಗ್ರಹಿಸಿ ದೀರ್ಘ ಮುತ್ತಿಗೆಗಳಲ್ಲೂ ಕೋಟೆಯನ್ನು ಉಳಿಸಿತು.",
                ),
            ),
        ),
        Fort(
            id = "bidar",
            name = "Bidar Fort",
            location = "Bidar",
            period = "Bahmani and Barid Shahi capital",
            description = "Massive laterite walls, royal palaces, mosques, and advanced water channels.",
            landmarks = listOf(
                Landmark(
                    name = "Rangeen Mahal",
                    subtitle = "Decorated royal palace",
                    x = 0.32f,
                    y = 0.32f,
                    storyEnglish = "Rangeen Mahal is known for carved wood, mother-of-pearl work, and courtly elegance.",
                    storyKannada = "ರಂಗೀನ್ ಮಹಲ್ ಮರದ ಕೆತ್ತನೆ, ಮುತ್ತಿನ ಅಲಂಕಾರ ಮತ್ತು ಅರಮನೆ ಸೌಂದರ್ಯಕ್ಕೆ ಪ್ರಸಿದ್ಧ.",
                ),
                Landmark(
                    name = "Solah Khamba Mosque",
                    subtitle = "Sixteen-pillar mosque",
                    x = 0.72f,
                    y = 0.42f,
                    storyEnglish = "Its broad prayer hall reflects the scale and confidence of Bidar's royal city.",
                    storyKannada = "ಇದರ ವಿಶಾಲ ಪ್ರಾರ್ಥನಾ ಮಂದಿರ ಬೀದರ್ ರಾಜನಗರದ ವೈಭವವನ್ನು ತೋರಿಸುತ್ತದೆ.",
                ),
                Landmark(
                    name = "Fort Gate",
                    subtitle = "Defensive entrance",
                    x = 0.48f,
                    y = 0.76f,
                    storyEnglish = "The bent entrance slowed attackers and gave defenders clear control from above.",
                    storyKannada = "ವಕ್ರ ಪ್ರವೇಶ ದಾರಿ ದಾಳಿಕೋರರನ್ನು ನಿಧಾನಗೊಳಿಸಿ ಮೇಲಿನಿಂದ ರಕ್ಷಕರಿಗೆ ಹಿಡಿತ ನೀಡುತ್ತಿತ್ತು.",
                ),
            ),
        ),
        Fort(
            id = "ballari",
            name = "Ballari Fort",
            location = "Ballari",
            period = "Hill fort expanded by Hyder Ali",
            description = "A dramatic hill fort with upper and lower defenses watching the plains.",
            landmarks = listOf(
                Landmark(
                    name = "Upper Fort",
                    subtitle = "Hilltop defence",
                    x = 0.55f,
                    y = 0.25f,
                    storyEnglish = "From the upper fort, guards could read movement across the plains long before danger arrived.",
                    storyKannada = "ಮೇಲ್ಕೋಟೆಯಿಂದ ರಕ್ಷಕರು ಅಪಾಯ ಬರುವ ಮುಂಚೆಯೇ ಮೈದಾನಗಳ ಚಲನವಲನ ನೋಡಬಹುದಾಗಿತ್ತು.",
                ),
                Landmark(
                    name = "Lower Fort",
                    subtitle = "Settlement wall",
                    x = 0.38f,
                    y = 0.60f,
                    storyEnglish = "The lower fort protected people, supplies, and paths climbing toward the summit.",
                    storyKannada = "ಕೆಳಕೋಟೆ ಜನರು, ಸರಬರಾಜು ಮತ್ತು ಬೆಟ್ಟದ ದಾರಿಗಳನ್ನು ರಕ್ಷಿಸುತ್ತಿತ್ತು.",
                ),
                Landmark(
                    name = "Rock Steps",
                    subtitle = "Climb route",
                    x = 0.72f,
                    y = 0.72f,
                    storyEnglish = "Stone steps made the climb possible while still forcing enemies into exposed narrow routes.",
                    storyKannada = "ಕಲ್ಲಿನ ಮೆಟ್ಟಿಲುಗಳು ಏರಲು ಸಹಾಯ ಮಾಡುತ್ತಾ ಶತ್ರುಗಳನ್ನು ಇಕ್ಕಟ್ಟಿನ ದಾರಿಗೆ ತರುತ್ತಿದ್ದವು.",
                ),
            ),
        ),
    )

    fun byId(id: String): Fort = forts.firstOrNull { it.id == id } ?: forts.first()
}
