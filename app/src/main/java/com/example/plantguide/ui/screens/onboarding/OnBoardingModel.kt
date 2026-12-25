package com.example.plantguide.ui.screens.onboarding


import com.example.plantguide.R

sealed class OnBoardingModel(
    val image: Int,
    val title: String,
    val description: String,
    val leftDecoration: Int,
    val rightDecoration: Int
) {

    data object FirstPage : OnBoardingModel(
        image = R.drawable.onboarding_1,
        title = "Akıllı Asistanınla Daha Fazla Bilgi",
        description ="Yapraklarını analiz ederek bitkinin neye ihtiyacı olduğunu keşfedebilen asistanımızla doğanın dilini çöz.",
        leftDecoration = R.drawable.leaf_5,
        rightDecoration = R.drawable.leaf_6
    )

    data object SecondPage: OnBoardingModel(
        image = R.drawable.onboarding_2,
        title = "Ekim Takvimimizi Keşfet",
        description = "Her bitki için en uygun ekim zamanlarını öğren, bahçeni doğru zamanda şenlendir.",
        leftDecoration = R.drawable.leaf_1,
        rightDecoration = R.drawable.leaf_7
    )

    data object ThirdPage : OnBoardingModel(
        image = R.drawable.onboarding_3,
        title = "Yapılacaklarını Hatırla",
        description = "Sulama, gübreleme, budama gibi tüm bakım görevlerini hatırlatıcılar ile kaçırma.",
        leftDecoration = R.drawable.leaf_5,
        rightDecoration = R.drawable.leaf_3
    )

    data object FourthPage : OnBoardingModel(
        image = R.drawable.onboarding_4,
        title = "Bitkilerinin Detaylarını Gör",
        description = "Her bitkinin özel bakım bilgilerine, gelişim takibine ve daha fazlasına tek bir yerden ulaş.",
        leftDecoration = R.drawable.leaf_5,
        rightDecoration = R.drawable.leaf_1
    )

    data object  FifthPage : OnBoardingModel(
        image = R.drawable.onboarding_5,
        title = "Notlarını Kaydet",
        description = "Gözlemlerini, bakım notlarını ve aklına takılan her detayı kaydederek bahçeni daha iyi tanı.",
        leftDecoration = R.drawable.leaf_5,
        rightDecoration = R.drawable.leaf_3
    )


}