package cc.osmannyildiz.programmingjokes.model

data class Joke(
//    val error: Boolean,
//    val category: String,
    val type: String,
//    val flags: Flags,
//    val id: Int,
//    val safe: Boolean,
//    val lang: String,

    // Not null if `type == "single"`
    val joke: String? = null,

    // Not null if `type == "twopart"`
    val setup: String? = null,
    val delivery: String? = null
)

//data class Flags(
//    val nsfw: Boolean,
//    val religious: Boolean,
//    val political: Boolean,
//    val racist: Boolean,
//    val sexist: Boolean,
//    val explicit: Boolean
//)
