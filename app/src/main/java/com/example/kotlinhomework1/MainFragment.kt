package com.example.kotlinhomework1

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import com.example.kotlinhomework1.databinding.FragmentMainBinding


class MainFragment : Fragment() {
    private lateinit var binding: FragmentMainBinding
    private lateinit var adapter: SerialAdapter
    private var listSerial = arrayListOf<SerialModel>()

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
       binding = FragmentMainBinding.inflate(inflater, container,false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        loadData()
        adapter = SerialAdapter(listSerial)
        binding.rvSerials.adapter = adapter
    }
    fun loadData(){
        listSerial.add(
            SerialModel(
                img = "https://kinogo.ec/uploads/mini/minifull/c60/1744216552-242951142.webp",
                name = "Трон: Арес",
                episode = "S1.E1",
                date ="25.09.2025",))

         listSerial.add(
            SerialModel(
                img = "https://avatars.mds.yandex.net/get-kinopoisk-image/1599028/0fa5bf50-d5ad-446f-a599-b26d070c8b99/600x900",
                name = "Тёмный рыцарь",
                episode = "E4",
                date ="July 18, 2008 ",))

         listSerial.add(
            SerialModel(
                img = "https://avatars.mds.yandex.net/get-kinopoisk-image/4774061/2a5e20c0-d017-48b8-a0e0-56b0e57168f3/220x330",
                name = "Чёрный рыцарь",
                episode = "S5.E1",
                date ="May 12, 2023",))

         listSerial.add(
            SerialModel(
                img = "https://avatars.mds.yandex.net/get-kinopoisk-image/4303601/fc08a24c-ae93-4ec3-85a8-c685049f4379/x195",
                name = "Младший сын семьи чеболей дорама",
                episode = "S16.E1",
                date ="18 ноября 2022",))

         listSerial.add(
            SerialModel(
                img = "https://avatars.mds.yandex.net/get-kinopoisk-image/10812607/f82a8574-10bf-4850-af8f-9816388fdffa/220x330",
                name = "Слепой ",
                episode = "S16.E1",
                date ="16 сентября 2022",))




        listSerial.add(
            SerialModel(
                img = "https://kinogo.ec/uploads/mini/minifull/c60/1744216552-242951142.webp",
                name = "Трон: Арес",
                episode = "S1.E1",
                date ="25.09.2025",))

         listSerial.add(
            SerialModel(
                img = "https://avatars.mds.yandex.net/get-kinopoisk-image/1599028/0fa5bf50-d5ad-446f-a599-b26d070c8b99/600x900",
                name = "Тёмный рыцарь",
                episode = "E4",
                date ="July 18, 2008 ",))

         listSerial.add(
            SerialModel(
                img = "https://avatars.mds.yandex.net/get-kinopoisk-image/4774061/2a5e20c0-d017-48b8-a0e0-56b0e57168f3/220x330",
                name = "Чёрный рыцарь",
                episode = "S5.E1",
                date ="May 12, 2023",))

         listSerial.add(
            SerialModel(
                img = "https://avatars.mds.yandex.net/get-kinopoisk-image/4303601/fc08a24c-ae93-4ec3-85a8-c685049f4379/x195",
                name = "Младший сын семьи чеболей дорама",
                episode = "S16.E1",
                date ="18 ноября 2022",))

         listSerial.add(
            SerialModel(
                img = "https://avatars.mds.yandex.net/get-kinopoisk-image/10812607/f82a8574-10bf-4850-af8f-9816388fdffa/220x330",
                name = "Слепой ",
                episode = "S16.E1",
                date ="16 сентября 2022",))




        listSerial.add(
            SerialModel(
                img = "https://kinogo.ec/uploads/mini/minifull/c60/1744216552-242951142.webp",
                name = "Трон: Арес",
                episode = "S1.E1",
                date ="25.09.2025",))

         listSerial.add(
            SerialModel(
                img = "https://avatars.mds.yandex.net/get-kinopoisk-image/1599028/0fa5bf50-d5ad-446f-a599-b26d070c8b99/600x900",
                name = "Тёмный рыцарь",
                episode = "E4",
                date ="July 18, 2008 ",))

         listSerial.add(
            SerialModel(
                img = "https://avatars.mds.yandex.net/get-kinopoisk-image/4774061/2a5e20c0-d017-48b8-a0e0-56b0e57168f3/220x330",
                name = "Чёрный рыцарь",
                episode = "S5.E1",
                date ="May 12, 2023",))

         listSerial.add(
            SerialModel(
                img = "https://avatars.mds.yandex.net/get-kinopoisk-image/4303601/fc08a24c-ae93-4ec3-85a8-c685049f4379/x195",
                name = "Младший сын семьи чеболей дорама",
                episode = "S16.E1",
                date ="18 ноября 2022",))

         listSerial.add(
            SerialModel(
                img = "https://avatars.mds.yandex.net/get-kinopoisk-image/10812607/f82a8574-10bf-4850-af8f-9816388fdffa/220x330",
                name = "Слепой ",
                episode = "S16.E1",
                date ="16 сентября 2022",))




        listSerial.add(
            SerialModel(
                img = "https://kinogo.ec/uploads/mini/minifull/c60/1744216552-242951142.webp",
                name = "Трон: Арес",
                episode = "S1.E1",
                date ="25.09.2025",))

         listSerial.add(
            SerialModel(
                img = "https://avatars.mds.yandex.net/get-kinopoisk-image/1599028/0fa5bf50-d5ad-446f-a599-b26d070c8b99/600x900",
                name = "Тёмный рыцарь",
                episode = "E4",
                date ="July 18, 2008 ",))

         listSerial.add(
            SerialModel(
                img = "https://avatars.mds.yandex.net/get-kinopoisk-image/4774061/2a5e20c0-d017-48b8-a0e0-56b0e57168f3/220x330",
                name = "Чёрный рыцарь",
                episode = "S5.E1",
                date ="May 12, 2023",))

         listSerial.add(
            SerialModel(
                img = "https://avatars.mds.yandex.net/get-kinopoisk-image/4303601/fc08a24c-ae93-4ec3-85a8-c685049f4379/x195",
                name = "Младший сын семьи чеболей дорама",
                episode = "S16.E1",
                date ="18 ноября 2022",))

         listSerial.add(
            SerialModel(
                img = "https://avatars.mds.yandex.net/get-kinopoisk-image/10812607/f82a8574-10bf-4850-af8f-9816388fdffa/220x330",
                name = "Слепой ",
                episode = "S16.E1",
                date ="16 сентября 2022",))





    }
            }


