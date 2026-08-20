plugins {
    alias(libs.plugins.foodgo.android.feature.presentation)
}

android {
    namespace = "com.space.feature.menu.presentation"
}
dependencies{
    implementation(projects.feature.menu.api)
    implementation(projects.feature.cart.api)
}