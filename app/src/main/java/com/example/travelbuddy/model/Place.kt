package com.example.travelbuddy.model

import androidx.annotation.DrawableRes
import com.example.travelbuddy.R

data class Place(
    val name: String,
    val location: String,
    val description: String,
    val latitude: Double,
    val longitude: Double,
    @DrawableRes val imageRes: Int
)

val samplePlaces = listOf(
    Place(
        "Eiffel Tower",
        "Paris, France",
        "The Eiffel Tower is an iconic wrought-iron lattice tower located on the Champ de Mars in Paris. " +
                "It was built for the 1889 World's Fair and stands at 324 meters tall. Known worldwide as a symbol of French art, culture, and engineering, " +
                "the tower attracts millions of visitors every year who come to admire panoramic views of the city from its observation decks.",
        48.8584,
        2.2945,
        R.drawable.eiffel
    ),
    Place(
        "Colosseum",
        "Rome, Italy",
        "The Colosseum is an ancient Roman gladiatorial arena and one of the greatest works of Roman architecture and engineering. " +
                "Constructed nearly 2,000 years ago, it hosted gladiator battles and public spectacles, holding up to 50,000 spectators. " +
                "Today, it stands as a powerful symbol of Imperial Rome’s grandeur and a major tourist attraction.",
        41.8902,
        12.4922,
        R.drawable.colosseum
    ),
    Place(
        "Statue of Liberty",
        "New York, USA",
        "The Statue of Liberty is a colossal neoclassical sculpture situated on Liberty Island in New York Harbor. " +
                "A gift from France to the United States, it represents freedom and democracy and welcomes millions of immigrants and tourists alike. " +
                "The statue stands 93 meters from the ground to the tip of the torch, serving as an enduring symbol of hope and liberty.",
        40.6892,
        -74.0445,
        R.drawable.liberty
    ),
    Place(
        "Taj Mahal",
        "Agra, India",
        "The Taj Mahal is an ivory-white marble mausoleum built by Mughal Emperor Shah Jahan in memory of his beloved wife Mumtaz Mahal. " +
                "A UNESCO World Heritage Site, it is famed for its breathtaking architecture, intricate carvings, and beautiful gardens. " +
                "It is often regarded as the ultimate symbol of love and a masterpiece of Mughal architecture.",
        27.1751,
        78.0421,
        R.drawable.tajmahal
    ),
    Place(
        "Great Wall of China",
        "China",
        "The Great Wall is a series of ancient fortifications built across northern China to protect Chinese states against invasions. " +
                "Stretching over 13,000 miles, it is the longest wall ever built and a testament to China's historical military ingenuity. " +
                "The Wall is an iconic symbol of China's strength and perseverance.",
        40.4319,
        116.5704,
        R.drawable.greatwall // Add this drawable later
    ),
    Place(
        "Sydney Opera House",
        "Sydney, Australia",
        "The Sydney Opera House is a multi-venue performing arts center famous for its distinctive sail-like design. " +
                "Opened in 1973, it is one of the 20th century’s most famous and distinctive buildings, hosting thousands of performances annually. " +
                "It is a symbol of Australia’s creative and cultural spirit.",
        -33.8568,
        151.2153,
        R.drawable.sydneyopera // Add this drawable later
    )
)
