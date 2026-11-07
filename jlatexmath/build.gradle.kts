plugins {
  id("java-toolchain-convention")
  id(libs.plugins.android.library.get().pluginId)
  id("tgx-module")
}

dependencies {
  implementation(libs.androidx.annotation)
}

android {
  namespace = "ru.noties.jlatexmath.android"

  defaultConfig {
    consumerProguardFiles("consumer-rules.pro")
  }

  // Tests of JLaTeXMath draw with java.awt, which Android doesn't have
  sourceSets["test"].java.directories.clear()
}
