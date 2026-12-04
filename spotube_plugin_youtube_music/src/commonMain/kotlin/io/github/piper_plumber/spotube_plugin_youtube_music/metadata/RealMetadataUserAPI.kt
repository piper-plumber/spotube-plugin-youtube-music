package io.github.piper_plumber.spotube_plugin_youtube_music.metadata

import org.spotube.plugin_interfaces.plugin_apis.metadata.user.MetadataUser
import org.spotube.plugin_interfaces.plugin_apis.metadata.user.MetadataUserAPI
import org.spotube.plugin_interfaces.plugin_apis.metadata.common.Thumbnail
import io.github.piper_plumber.spotube_plugin_youtube_music.core.innertube.YouTube
import io.github.piper_plumber.spotube_plugin_youtube_music.core.innertube.models.AccountInfo

internal fun AccountInfo.toMetadataUser(): MetadataUser {
    val thumbnails = thumbnailUrl?.let {
        listOf(Thumbnail(url = it, width = 300, height = 300))
    }.orEmpty()

    return MetadataUser(
        id = channelHandle ?: email ?: name,
        username = channelHandle ?: email ?: name,
        displayName = name,
        thumbnails = thumbnails,
        externalUri = channelHandle?.let { "https://music.youtube.com/channel/$it" }
    )
}

class RealMetadataUserAPI(val youTube: YouTube) : MetadataUserAPI {
    override suspend fun getUser(id: String): MetadataUser {
        return youTube.accountInfo().getOrThrow().toMetadataUser()
    }
}