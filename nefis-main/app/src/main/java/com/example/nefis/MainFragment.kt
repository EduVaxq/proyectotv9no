package com.example.nefis

import android.content.Intent
import android.os.Bundle
import android.view.View
import androidx.core.content.ContextCompat
import androidx.leanback.app.BrowseSupportFragment
import androidx.leanback.widget.ArrayObjectAdapter
import androidx.leanback.widget.HeaderItem
import androidx.leanback.widget.ListRow
import androidx.leanback.widget.ListRowPresenter
import androidx.leanback.widget.OnItemViewClickedListener

class MainFragment: BrowseSupportFragment() {
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        title = getString(R.string.titulo)
        brandColor = ContextCompat.getColor(requireContext(), R.color.lalotv_yellow_orange)
        searchAffordanceColor = ContextCompat.getColor(requireContext(), R.color.lalotv_yellow_orange)

        val categories = ArrayObjectAdapter(ListRowPresenter())

        categories.add(categoryRow(1, "Videojuegos", listOf(
            Video("Boy Essentials", "Videojuegos", R.mipmap.videojuegos_1, "Las vibras que quiero dar", R.raw.videojuegos_1),
            Video("PKMN D&P", "Videojuegos", R.mipmap.videojuegos_2, "Una de las mejores generaciones de PKMN", R.raw.videojuegos_2),
            Video("Dark Souls Remastered", "Videojuegos", R.mipmap.videojuegos_3, "Edit de uno de los mejores juegos jamás hechos, te amo Dark Souls", R.raw.videojuegos_3),
            Video("MH", "Videojuegos", R.mipmap.videojuegos_4, "Vibras hermosas de los antiguos Monster Hunter", R.raw.videojuegos_4),
            Video("Orale cocaso", "Videojuegos", R.mipmap.videojuegos_5, "Experiencia promedio en MH", R.raw.videojuegos_5),
        )))

        categories.add(categoryRow(2, "Anime/Manga", listOf(
            Video("The Guy She Was Interested In Wasn't a Guy At All The Animation", "Anime/Manga", R.mipmap.anime_1, "Teaser trailer de una adaptación anime por venir en 2027", R.raw.anime_1),
            Video("Jibanyan clasista", "Anime/Manga", R.mipmap.anime_2, "Meme de Yokai Watch protagonizado por la mascota de la franquicia", R.raw.anime_2),
            Video("Arte Fan Ghibli", "Anime/Manga", R.mipmap.anime_3, "Manualidad decorativa con temática de Ponyo En El Acantilado", R.raw.anime_3),
            Video("Clip de Chowder (no anime)", "Anime/Manga", R.mipmap.anime_4, "Clip de uno de mis momentos favoritos de una de mis caricaturas favoritas", R.raw.anime_4),
            Video("Momonga de Chiikawa", "Anime/Manga", R.mipmap.anime_5, "Recreación de un momento viral de Momonga, personaje de Chiikawa", R.raw.anime_5),
        )))

        categories.add(categoryRow(3, "Gatos", listOf(
            Video("Griseldo el Gato", "Gatos", R.mipmap.gatos_1, "Griseldo echando la hueva", R.raw.gatos_1),
            Video("Gato Papitas", "Gatos", R.mipmap.gatos_2, "Gato comiendo papitas", R.raw.gatos_2),
            Video("Gato Clasista", "Gatos", R.mipmap.gatos_3, "Gato menso se cree fino y no quiere comer croqueta economica (a pesar de que lo encontraron en la basura)", R.raw.gatos_3),
            Video("Pepinillo Rick", "Gatos", R.mipmap.gatos_4, "Gato recrea clip viral de Rick y Morty", R.raw.gatos_4),
            Video("<3 de melón", "Gatos", R.mipmap.gatos_5, "Gatito bonito con canción bonita de fondo", R.raw.gatos_5),
        )))

        categories.add(categoryRow(4, "Perros", listOf(
            Video("Perrito Bonito", "Perros", R.mipmap.perros_1, "Perrito bonito aparece en camara", R.raw.perros_1),
            Video("Perrosapo Chamba", "Perros", R.mipmap.perros_2, "Perro Sapo IA chambeando (soy ese)", R.raw.perros_2),
            Video("RIP Doge", "Perros", R.mipmap.perros_3, "Visitando la estatua en honor a la perrita Kabosu, leyenda de internet", R.raw.perros_3),
            Video("Chihuahua Animoso", "Perros", R.mipmap.perros_4, "Un mensaje de animo de parte de un chihuahua", R.raw.perros_4),
            Video("Perro Floral", "Perros", R.mipmap.perros_5, "Perrito con un regalo para ti <3", R.raw.perros_5),
        )))

        categories.add(categoryRow(5, "Música", listOf(
            Video("Evanescence Bring Me To Life", "Música", R.mipmap.musica_1, "La canción que todos conocimos por AMVs", R.raw.musica_1),
            Video("Homero x Fortnite x Daft Punk", "Música", R.mipmap.musica_2, "Hermoso clip de la experiencia de Daft Punk en Fortnite (2025)", R.raw.musica_2),
            Video("Scary Monsters", "Música", R.mipmap.musica_3, "Clip durisimo con final inesperado", R.raw.musica_3),
            Video("D>E>A>T>H>M>E>T>A>L", "Música", R.mipmap.musica_4, "Creación de playera con la canción insignia de Panchiko, D>E>A>T>H>M>E>T>A>L de fondo", R.raw.musica_4),
            Video("The Fall Of Time", "Música", R.mipmap.musica_5, "Tutorial de uno de los riffs más duros del hardcore dosmilero", R.raw.musica_5),
        )))

        adapter = categories

        onItemViewClickedListener = OnItemViewClickedListener { _, video, _, _ ->
            val intent = Intent(requireContext(), PlayActivity::class.java).apply {
                putExtra(PlayActivity.MOVIE_EXTRA, video as Video)
            }
            startActivity(intent)
        }
    }

    private fun categoryRow(id: Long, title: String, videos: List<Video>): ListRow {
        val adapter = ArrayObjectAdapter(Card())
        adapter.addAll(0, videos)
        return ListRow(HeaderItem(id, title), adapter)
    }
}
