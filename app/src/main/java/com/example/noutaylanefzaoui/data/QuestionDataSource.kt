package com.example.noutaylanefzaoui.data

import com.example.noutaylanefzaoui.R

object QuestionDataSource {

    fun getQuestions(
        category: QuestionCategory,
        difficulty: Difficulty? = null
    ): List<Question> {
        val allQuestions = getQuestionsByCategory(category)
        return if (difficulty != null) {
            allQuestions.filter { it.difficulty == difficulty }
        } else {
            allQuestions
        }
    }

    private fun getQuestionsByCategory(category: QuestionCategory): List<Question> {
        return when (category) {
            QuestionCategory.PUNIC -> getPunicQuestions()
            else -> getPlaceholderQuestions(category)
        }
    }

    private fun getPunicQuestions(): List<Question> {
        return listOf(
            // EASY questions (5)
            Question(
                questionText = "What was the name of the famous general from Carthage who crossed the Alps with elephants?",
                imageResourceId = R.drawable.hannibal,
                options = listOf(
                    "Hannibal Barca",
                    "Hasdrubal",
                    "Mago",
                    "Hamilcar"
                ),
                correctAnswerIndex = 0,
                difficulty = Difficulty.EASY,
                explanation = "Hannibal Barca (247-183 BC) is Carthage's most famous general. He famously crossed the Alps with war elephants during the Second Punic War.",
                category = QuestionCategory.PUNIC
            ),
            Question(
                questionText = "Where was the ancient city of Carthage located?",
                imageResourceId = R.drawable.carthage_map,
                options = listOf(
                    "Near modern-day Tunis",
                    "Near Sousse",
                    "Near Bizerte",
                    "Near Sfax"
                ),
                correctAnswerIndex = 0,
                difficulty = Difficulty.EASY,
                explanation = "Carthage was located on the Gulf of Tunis, near modern-day Tunis, Tunisia.",
                category = QuestionCategory.PUNIC
            ),
            Question(
                questionText = "What were the famous harbors of Carthage called?",
                imageResourceId = R.drawable.punic_ports,
                options = listOf(
                    "The Punic Ports",
                    "The Roman Harbors",
                    "The Phoenician Docks",
                    "The Mediterranean Gates"
                ),
                correctAnswerIndex = 0,
                difficulty = Difficulty.EASY,
                explanation = "The Punic Ports of Carthage were a sophisticated circular commercial port and rectangular military port.",
                category = QuestionCategory.PUNIC
            ),
            Question(
                questionText = "Who was the legendary founder of Carthage according to myth?",
                imageResourceId = R.drawable.queen_dido,
                options = listOf(
                    "Queen Dido (Elissa)",
                    "King Priam",
                    "Aeneas",
                    "Hercules"
                ),
                correctAnswerIndex = 0,
                difficulty = Difficulty.EASY,
                explanation = "According to legend, Queen Dido (also known as Elissa) founded Carthage in 814 BC after fleeing the city of Tyre.",
                category = QuestionCategory.PUNIC
            ),
            Question(
                questionText = "What was the main religion of ancient Carthage?",
                imageResourceId = R.drawable.tanit_symbol,
                options = listOf(
                    "Punic religion (Phoenician deities)",
                    "Roman mythology",
                    "Greek mythology",
                    "Egyptian religion"
                ),
                correctAnswerIndex = 0,
                difficulty = Difficulty.EASY,
                explanation = "Carthaginians practiced the Punic religion, which was derived from Phoenician religion with chief gods Baal Hammon and Tanit.",
                category = QuestionCategory.PUNIC
            ),
            // MEDIUM questions (5)
            Question(
                questionText = "The Punic Tophet of Carthage was primarily used for what purpose?",
                imageResourceId = R.drawable.tophet,
                options = listOf(
                    "Child burial sanctuary",
                    "Military barracks",
                    "Trading market",
                    "Royal palace"
                ),
                correctAnswerIndex = 0,
                difficulty = Difficulty.MEDIUM,
                explanation = "The Tophet was a sacred sanctuary where urns containing the remains of children were buried, associated with the deities Baal Hammon and Tanit.",
                category = QuestionCategory.PUNIC
            ),
            Question(
                questionText = "Which Punic site in Tunisia is a UNESCO World Heritage site known for its well-preserved Punic houses?",
                imageResourceId = R.drawable.kerkouane,
                options = listOf(
                    "Kerkouane",
                    "Carthage",
                    "Utique",
                    "Leptis Parva"
                ),
                correctAnswerIndex = 0,
                difficulty = Difficulty.MEDIUM,
                explanation = "Kerkouane on the Cap Bon peninsula is unique because it was abandoned and never rebuilt by Romans, preserving its original Punic layout.",
                category = QuestionCategory.PUNIC
            ),
            Question(
                questionText = "What was the name of the supreme god of Carthage?",
                imageResourceId = R.drawable.baal_hammon,
                options = listOf(
                    "Baal Hammon",
                    "Tanit",
                    "Melqart",
                    "Eshmun"
                ),
                correctAnswerIndex = 0,
                difficulty = Difficulty.MEDIUM,
                explanation = "Baal Hammon was the chief god of Carthage, often depicted with a throne and associated with fertility and the sun.",
                category = QuestionCategory.PUNIC
            ),
            Question(
                questionText = "What was the Punic name for the goddess associated with Carthage?",
                imageResourceId = R.drawable.goddess_tanit,
                options = listOf(
                    "Tanit",
                    "Astarte",
                    "Isis",
                    "Athena"
                ),
                correctAnswerIndex = 0,
                difficulty = Difficulty.MEDIUM,
                explanation = "Tanit was the principal goddess of Carthage, often depicted as a symbol with a circle, triangle, and horizontal bar.",
                category = QuestionCategory.PUNIC
            ),
            Question(
                questionText = "The Punic Wars were fought between Carthage and which empire?",
                imageResourceId = R.drawable.punic_wars,
                options = listOf(
                    "The Roman Republic",
                    "The Greek Empire",
                    "The Egyptian Empire",
                    "The Persian Empire"
                ),
                correctAnswerIndex = 0,
                difficulty = Difficulty.MEDIUM,
                explanation = "The three Punic Wars (264-146 BC) were fought between Carthage and the Roman Republic, resulting in Rome's dominance.",
                category = QuestionCategory.PUNIC
            ),
            // HARD questions (5)
            Question(
                questionText = "What was the 'Cothon' of Carthage?",
                imageResourceId = R.drawable.cothon,
                options = listOf(
                    "An artificial military harbor",
                    "A religious temple",
                    "A government building",
                    "A city wall"
                ),
                correctAnswerIndex = 0,
                difficulty = Difficulty.HARD,
                explanation = "The Cothon was Carthage's famous artificial harbor, featuring a circular naval base that could dock up to 220 ships.",
                category = QuestionCategory.PUNIC
            ),
            Question(
                questionText = "Which Punic site contains the oldest Punic inscriptions in Tunisia?",
                imageResourceId = R.drawable.utique,
                options = listOf(
                    "Utique (Utica)",
                    "Carthage",
                    "Kerkouane",
                    "Hadrumetum"
                ),
                correctAnswerIndex = 0,
                difficulty = Difficulty.HARD,
                explanation = "Utique (Utica) was an ancient Phoenician settlement north of Carthage, containing some of the oldest Punic inscriptions.",
                category = QuestionCategory.PUNIC
            ),
            Question(
                questionText = "What was the name of the council of elders that governed Carthage?",
                imageResourceId = R.drawable.hundred_four,
                options = listOf(
                    "The Hundred and Four",
                    "The Senate",
                    "The Assembly",
                    "The Council of Ten"
                ),
                correctAnswerIndex = 0,
                difficulty = Difficulty.HARD,
                explanation = "The Hundred and Four (or Tribunal of the Hundred) was an aristocratic council that served as the supreme judicial body of Carthage.",
                category = QuestionCategory.PUNIC
            ),
            Question(
                questionText = "Which Roman general completely destroyed Carthage in 146 BC?",
                imageResourceId = R.drawable.scipio,
                options = listOf(
                    "Scipio Aemilianus",
                    "Julius Caesar",
                    "Pompey",
                    "Marcus Aurelius"
                ),
                correctAnswerIndex = 0,
                difficulty = Difficulty.HARD,
                explanation = "Scipio Aemilianus (Scipio Africanus the Younger) led the final siege that destroyed Carthage in the Third Punic War.",
                category = QuestionCategory.PUNIC
            ),
            Question(
                questionText = "What was the 'Tophet of Salammbo'?",
                imageResourceId = R.drawable.tophet_salammbo,
                options = listOf(
                    "The largest Punic sanctuary found in Carthage",
                    "The main temple of Carthage",
                    "The royal cemetery",
                    "Hannibal's palace ruins"
                ),
                correctAnswerIndex = 0,
                difficulty = Difficulty.HARD,
                explanation = "The Tophet of Salammbo is the largest Punic sanctuary discovered in the Punic ports district of Carthage.",
                category = QuestionCategory.PUNIC
            )
        )
    }

    private fun getPlaceholderQuestions(category: QuestionCategory): List<Question> {
        return listOf(
            Question(
                questionText = "${category.icon} ${category.displayName} - Sample Question 1",
                imageResourceId = android.R.drawable.ic_menu_gallery,
                options = listOf("Option A", "Option B", "Option C", "Option D"),
                correctAnswerIndex = 0,
                difficulty = Difficulty.EASY,
                explanation = "This is a placeholder question. Add real questions about ${category.displayName}.",
                category = category
            ),
            Question(
                questionText = "${category.icon} ${category.displayName} - Sample Question 2",
                imageResourceId = android.R.drawable.ic_menu_gallery,
                options = listOf("Option A", "Option B", "Option C", "Option D"),
                correctAnswerIndex = 0,
                difficulty = Difficulty.MEDIUM,
                explanation = "This is a placeholder question. Add real content for ${category.displayName}.",
                category = category
            ),
            Question(
                questionText = "${category.icon} ${category.displayName} - Sample Question 3",
                imageResourceId = android.R.drawable.ic_menu_gallery,
                options = listOf("Option A", "Option B", "Option C", "Option D"),
                correctAnswerIndex = 0,
                difficulty = Difficulty.HARD,
                explanation = "Please add real questions about Tunisian ${category.displayName.lowercase()}.",
                category = category
            )
        )
    }

    fun getAllCategories(): List<QuestionCategory> {
        return QuestionCategory.values().toList()
    }
}