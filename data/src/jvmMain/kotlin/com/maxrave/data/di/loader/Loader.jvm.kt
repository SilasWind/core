package com.maxrave.data.di.loader

import com.windmusic.media_jvm.di.loadVlcModule

actual fun loadMediaService() {
    loadVlcModule()
}
