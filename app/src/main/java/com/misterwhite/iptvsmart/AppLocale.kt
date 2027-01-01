package com.misterwhite.iptvsmart

import android.content.Context
import android.content.res.Configuration
import androidx.annotation.StringRes
import java.util.Locale

/** Langues de l'interface ; chacune s'affiche dans sa propre langue. */
enum class AppLanguage(val tag: String, val label: String) {
    ENGLISH("en", "English"),
    FRENCH("fr", "Français"),
    SPANISH("es", "Español"),
    PORTUGUESE("pt", "Português"),
}

/**
 * Langue de l'appli, choisie dans le Profil et gardée sur le téléphone.
 * Tant que rien n'est choisi, l'appli suit la langue du téléphone, ou
 * l'anglais s'il est réglé sur une langue non prise en charge.
 */
object AppLocale {
    private const val FILE = "language"
    private const val KEY_LANGUAGE = "language"

    private lateinit var baseContext: Context
    private lateinit var localizedContext: Context

    var language: AppLanguage = AppLanguage.FRENCH
        private set

    /** Pour les dates et les nombres. */
    val locale: Locale get() = Locale.forLanguageTag(language.tag)

    /** À appeler avant tout affichage, au démarrage de l'appli. */
    fun init(context: Context) {
        baseContext = context
        val saved = prefs().getString(KEY_LANGUAGE, null)
        apply(AppLanguage.entries.firstOrNull { it.tag == saved } ?: phoneLanguage())
    }

    /** Enregistre le choix ; l'activité affichée doit ensuite être recréée. */
    fun choose(language: AppLanguage) {
        prefs().edit().putString(KEY_LANGUAGE, language.tag).apply()
        apply(language)
    }

    /** Ne change que la langue : le reste (rotation, taille du texte) vient toujours du téléphone. */
    fun override() = Configuration().apply {
        fontScale = 0f
        setLocale(AppLocale.locale)
    }

    fun text(@StringRes id: Int, vararg args: Any): String = localizedContext.getString(id, *args)

    private fun apply(language: AppLanguage) {
        this.language = language
        localizedContext = baseContext.createConfigurationContext(override())
    }

    private fun phoneLanguage(): AppLanguage {
        val locales = baseContext.resources.configuration.locales
        return (0 until locales.size()).firstNotNullOfOrNull { i ->
            AppLanguage.entries.firstOrNull { it.tag == locales[i].language }
        } ?: AppLanguage.ENGLISH
    }

    private fun prefs() = baseContext.getSharedPreferences(FILE, Context.MODE_PRIVATE)
}

/** Texte de l'interface dans la langue choisie, utilisable aussi hors des écrans Compose. */
fun tr(@StringRes id: Int, vararg args: Any): String = AppLocale.text(id, *args)
