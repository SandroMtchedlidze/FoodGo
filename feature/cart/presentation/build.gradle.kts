plugins {
    alias(libs.plugins.foodgo.android.feature.presentation)
}

android {
    namespace = "com.space.feature.cart.presentation"
}
dependencies {
    implementation(projects.feature.cart.api)
}