package com.fikri.chatbotpenjualan.ui.components

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

/**
 * Koleksi ikon vektor bergaya Lucide (24x24) untuk komponen SapaMart.
 */
object SapaMartIcons {

    val StarFilled: ImageVector by lazy {
        ImageVector.Builder(
            name = "StarFilled",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color.Black),
                stroke = SolidColor(Color.Black),
                strokeLineWidth = 1.6f,
                strokeLineJoin = StrokeJoin.Round,
            ) {
                moveTo(12f, 2.5f)
                lineTo(14.94f, 8.46f)
                lineTo(21.52f, 9.42f)
                lineTo(16.76f, 14.05f)
                lineTo(17.88f, 20.6f)
                lineTo(12f, 17.51f)
                lineTo(6.12f, 20.6f)
                lineTo(7.24f, 14.05f)
                lineTo(2.48f, 9.42f)
                lineTo(9.06f, 8.46f)
                close()
            }
        }.build()
    }

    val Plus: ImageVector by lazy {
        ImageVector.Builder(
            name = "Plus",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                stroke = SolidColor(Color.Black),
                strokeLineWidth = 2.6f,
                strokeLineCap = StrokeCap.Round,
            ) {
                moveTo(5f, 12f)
                lineTo(19f, 12f)
                moveTo(12f, 5f)
                lineTo(12f, 19f)
            }
        }.build()
    }

    val Check: ImageVector by lazy {
        ImageVector.Builder(
            name = "Check",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                stroke = SolidColor(Color.Black),
                strokeLineWidth = 2.6f,
                strokeLineCap = StrokeCap.Round,
                strokeLineJoin = StrokeJoin.Round,
            ) {
                moveTo(20f, 6f)
                lineTo(9f, 17f)
                lineTo(4f, 12f)
            }
        }.build()
    }

    val ShoppingBag: ImageVector by lazy {
        ImageVector.Builder(
            name = "ShoppingBag",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                stroke = SolidColor(Color.Black),
                strokeLineWidth = 2.1f,
                strokeLineCap = StrokeCap.Round,
                strokeLineJoin = StrokeJoin.Round,
            ) {
                moveTo(6f, 2f)
                lineTo(3f, 6f)
                lineTo(3f, 20f)
                curveTo(3f, 21.1046f, 3.8954f, 22f, 5f, 22f)
                lineTo(19f, 22f)
                curveTo(20.1046f, 22f, 21f, 21.1046f, 21f, 20f)
                lineTo(21f, 6f)
                lineTo(18f, 2f)
                close()
                moveTo(3f, 6f)
                lineTo(21f, 6f)
                moveTo(16f, 10f)
                curveTo(16f, 12.2091f, 14.2091f, 14f, 12f, 14f)
                curveTo(9.7909f, 14f, 8f, 12.2091f, 8f, 10f)
            }
        }.build()
    }

    val MessageSquareText: ImageVector by lazy {
        ImageVector.Builder(
            name = "MessageSquareText",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                stroke = SolidColor(Color.Black),
                strokeLineWidth = 2f,
                strokeLineCap = StrokeCap.Round,
                strokeLineJoin = StrokeJoin.Round,
            ) {
                moveTo(21f, 15f)
                curveTo(21f, 16.1046f, 20.1046f, 17f, 19f, 17f)
                lineTo(7f, 17f)
                lineTo(3f, 21f)
                lineTo(3f, 5f)
                curveTo(3f, 3.8954f, 3.8954f, 3f, 5f, 3f)
                lineTo(19f, 3f)
                curveTo(20.1046f, 3f, 21f, 3.8954f, 21f, 5f)
                close()
                moveTo(13f, 8f)
                lineTo(7f, 8f)
                moveTo(17f, 12f)
                lineTo(7f, 12f)
            }
        }.build()
    }

    val Home: ImageVector by lazy {
        ImageVector.Builder(
            name = "Home",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                stroke = SolidColor(Color.Black),
                strokeLineWidth = 2.1f,
                strokeLineCap = StrokeCap.Round,
                strokeLineJoin = StrokeJoin.Round,
            ) {
                moveTo(15f, 21f)
                lineTo(15f, 13f)
                curveTo(15f, 12.4477f, 14.5523f, 12f, 14f, 12f)
                lineTo(10f, 12f)
                curveTo(9.4477f, 12f, 9f, 12.4477f, 9f, 13f)
                lineTo(9f, 21f)
                moveTo(3f, 10f)
                curveTo(3f, 9.37f, 3.296f, 8.776f, 3.8f, 8.4f)
                lineTo(10.8f, 3.15f)
                curveTo(11.511f, 2.617f, 12.489f, 2.617f, 13.2f, 3.15f)
                lineTo(20.2f, 8.4f)
                curveTo(20.704f, 8.776f, 21f, 9.37f, 21f, 10f)
                lineTo(21f, 19f)
                curveTo(21f, 20.1046f, 20.1046f, 21f, 19f, 21f)
                lineTo(5f, 21f)
                curveTo(3.8954f, 21f, 3f, 20.1046f, 3f, 19f)
                close()
            }
        }.build()
    }

    val Package: ImageVector by lazy {
        ImageVector.Builder(
            name = "Package",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                stroke = SolidColor(Color.Black),
                strokeLineWidth = 2.1f,
                strokeLineCap = StrokeCap.Round,
                strokeLineJoin = StrokeJoin.Round,
            ) {
                moveTo(11f, 21.73f)
                curveTo(11.619f, 22.087f, 12.381f, 22.087f, 13f, 21.73f)
                lineTo(20f, 17.73f)
                curveTo(20.619f, 17.372f, 21f, 16.713f, 21f, 16f)
                lineTo(21f, 8f)
                curveTo(21f, 7.287f, 20.619f, 6.628f, 20f, 6.27f)
                lineTo(13f, 2.27f)
                curveTo(12.381f, 1.913f, 11.619f, 1.913f, 11f, 2.27f)
                lineTo(4f, 6.27f)
                curveTo(3.381f, 6.628f, 3f, 7.287f, 3f, 8f)
                lineTo(3f, 16f)
                curveTo(3f, 16.713f, 3.381f, 17.372f, 4f, 17.73f)
                close()
                moveTo(12f, 22f)
                lineTo(12f, 12f)
                moveTo(3.3f, 7f)
                lineTo(12f, 12f)
                lineTo(20.7f, 7f)
                moveTo(7.5f, 4.27f)
                lineTo(16.5f, 9.42f)
            }
        }.build()
    }

    val Sparkles: ImageVector by lazy {
        ImageVector.Builder(
            name = "Sparkles",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                stroke = SolidColor(Color.Black),
                strokeLineWidth = 2.2f,
                strokeLineCap = StrokeCap.Round,
                strokeLineJoin = StrokeJoin.Round,
            ) {
                moveTo(12f, 2.5f)
                curveTo(13f, 8.5f, 15.5f, 11f, 21.5f, 12f)
                curveTo(15.5f, 13f, 13f, 15.5f, 12f, 21.5f)
                curveTo(11f, 15.5f, 8.5f, 13f, 2.5f, 12f)
                curveTo(8.5f, 11f, 11f, 8.5f, 12f, 2.5f)
                close()
                moveTo(19.5f, 3f)
                lineTo(19.5f, 6.5f)
                moveTo(21.25f, 4.75f)
                lineTo(17.75f, 4.75f)
                moveTo(4.5f, 17.5f)
                lineTo(4.5f, 19.5f)
                moveTo(5.5f, 18.5f)
                lineTo(3.5f, 18.5f)
            }
        }.build()
    }

    val Clock: ImageVector by lazy {
        ImageVector.Builder(
            name = "Clock",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                stroke = SolidColor(Color.Black),
                strokeLineWidth = 2.1f,
                strokeLineCap = StrokeCap.Round,
                strokeLineJoin = StrokeJoin.Round,
            ) {
                moveTo(12f, 2f)
                curveTo(17.5228f, 2f, 22f, 6.4772f, 22f, 12f)
                curveTo(22f, 17.5228f, 17.5228f, 22f, 12f, 22f)
                curveTo(6.4772f, 22f, 2f, 17.5228f, 2f, 12f)
                curveTo(2f, 6.4772f, 6.4772f, 2f, 12f, 2f)
                close()
                moveTo(12f, 6f)
                lineTo(12f, 12f)
                lineTo(16f, 14f)
            }
        }.build()
    }

    val User: ImageVector by lazy {
        ImageVector.Builder(
            name = "User",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                stroke = SolidColor(Color.Black),
                strokeLineWidth = 2.1f,
                strokeLineCap = StrokeCap.Round,
                strokeLineJoin = StrokeJoin.Round,
            ) {
                moveTo(19f, 21f)
                lineTo(19f, 19f)
                curveTo(19f, 16.7909f, 17.2091f, 15f, 15f, 15f)
                lineTo(9f, 15f)
                curveTo(6.7909f, 15f, 5f, 16.7909f, 5f, 19f)
                lineTo(5f, 21f)
                moveTo(12f, 3f)
                curveTo(14.2091f, 3f, 16f, 4.7909f, 16f, 7f)
                curveTo(16f, 9.2091f, 14.2091f, 11f, 12f, 11f)
                curveTo(9.7909f, 11f, 8f, 9.2091f, 8f, 7f)
                curveTo(8f, 4.7909f, 9.7909f, 3f, 12f, 3f)
                close()
            }
        }.build()
    }

    val Search: ImageVector by lazy {
        ImageVector.Builder(
            name = "Search",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                stroke = SolidColor(Color.Black),
                strokeLineWidth = 2.1f,
                strokeLineCap = StrokeCap.Round,
                strokeLineJoin = StrokeJoin.Round,
            ) {
                moveTo(11f, 3f)
                curveTo(15.4183f, 3f, 19f, 6.5817f, 19f, 11f)
                curveTo(19f, 15.4183f, 15.4183f, 19f, 11f, 19f)
                curveTo(6.5817f, 19f, 3f, 15.4183f, 3f, 11f)
                curveTo(3f, 6.5817f, 6.5817f, 3f, 11f, 3f)
                close()
                moveTo(21f, 21f)
                lineTo(16.65f, 16.65f)
            }
        }.build()
    }

    val X: ImageVector by lazy {
        ImageVector.Builder(
            name = "X",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                stroke = SolidColor(Color.Black),
                strokeLineWidth = 2.1f,
                strokeLineCap = StrokeCap.Round,
                strokeLineJoin = StrokeJoin.Round,
            ) {
                moveTo(18f, 6f)
                lineTo(6f, 18f)
                moveTo(6f, 6f)
                lineTo(18f, 18f)
            }
        }.build()
    }

    val ArrowRight: ImageVector by lazy {
        ImageVector.Builder(
            name = "ArrowRight",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                stroke = SolidColor(Color.Black),
                strokeLineWidth = 2.5f,
                strokeLineCap = StrokeCap.Round,
                strokeLineJoin = StrokeJoin.Round,
            ) {
                moveTo(5f, 12f)
                lineTo(19f, 12f)
                moveTo(12f, 5f)
                lineTo(19f, 12f)
                lineTo(12f, 19f)
            }
        }.build()
    }

    val ArrowLeft: ImageVector by lazy {
        ImageVector.Builder(
            name = "ArrowLeft",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                stroke = SolidColor(Color.Black),
                strokeLineWidth = 2.1f,
                strokeLineCap = StrokeCap.Round,
                strokeLineJoin = StrokeJoin.Round,
            ) {
                moveTo(19f, 12f)
                lineTo(5f, 12f)
                moveTo(12f, 19f)
                lineTo(5f, 12f)
                lineTo(12f, 5f)
            }
        }.build()
    }

    val ChevronRight: ImageVector by lazy {
        ImageVector.Builder(
            name = "ChevronRight",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                stroke = SolidColor(Color.Black),
                strokeLineWidth = 2.2f,
                strokeLineCap = StrokeCap.Round,
                strokeLineJoin = StrokeJoin.Round,
            ) {
                moveTo(9f, 18f)
                lineTo(15f, 12f)
                lineTo(9f, 6f)
            }
        }.build()
    }

    val Minus: ImageVector by lazy {
        ImageVector.Builder(
            name = "Minus",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                stroke = SolidColor(Color.Black),
                strokeLineWidth = 2.5f,
                strokeLineCap = StrokeCap.Round,
            ) {
                moveTo(5f, 12f)
                lineTo(19f, 12f)
            }
        }.build()
    }

    val ShieldCheck: ImageVector by lazy {
        ImageVector.Builder(
            name = "ShieldCheck",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                stroke = SolidColor(Color.Black),
                strokeLineWidth = 2f,
                strokeLineCap = StrokeCap.Round,
                strokeLineJoin = StrokeJoin.Round,
            ) {
                moveTo(20f, 13f)
                curveTo(20f, 18f, 16.5f, 20.5f, 12.34f, 21.95f)
                curveTo(12.1222f, 22.0238f, 11.8855f, 22.0203f, 11.67f, 21.94f)
                curveTo(7.5f, 20.5f, 4f, 18f, 4f, 13f)
                lineTo(4f, 6f)
                curveTo(4f, 5.4477f, 4.4477f, 5f, 5f, 5f)
                curveTo(7f, 5f, 9.5f, 3.8f, 11.24f, 2.28f)
                curveTo(11.6719f, 1.911f, 12.3081f, 1.911f, 12.74f, 2.28f)
                curveTo(14.5f, 3.8f, 17f, 5f, 19f, 5f)
                curveTo(19.5523f, 5f, 20f, 5.4477f, 20f, 6f)
                close()
                moveTo(9f, 12f)
                lineTo(11f, 14f)
                lineTo(15f, 10f)
            }
        }.build()
    }

    val ShoppingCart: ImageVector by lazy {
        ImageVector.Builder(
            name = "ShoppingCart",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                stroke = SolidColor(Color.Black),
                strokeLineWidth = 2.2f,
                strokeLineCap = StrokeCap.Round,
                strokeLineJoin = StrokeJoin.Round,
            ) {
                moveTo(2f, 2f)
                lineTo(4.5f, 2f)
                lineTo(7.1f, 14.3f)
                curveTo(7.2f, 14.8f, 7.5f, 15.2f, 7.9f, 15.5f)
                curveTo(8.3f, 15.8f, 8.8f, 16f, 9.3f, 16f)
                lineTo(18.5f, 16f)
                curveTo(19f, 16f, 19.5f, 15.8f, 19.9f, 15.5f)
                curveTo(20.3f, 15.2f, 20.6f, 14.8f, 20.7f, 14.3f)
                lineTo(22f, 6.5f)
                lineTo(5.5f, 6.5f)
                moveTo(9f, 20.5f)
                curveTo(9f, 21.0523f, 8.5523f, 21.5f, 8f, 21.5f)
                curveTo(7.4477f, 21.5f, 7f, 21.0523f, 7f, 20.5f)
                curveTo(7f, 19.9477f, 7.4477f, 19.5f, 8f, 19.5f)
                curveTo(8.5523f, 19.5f, 9f, 19.9477f, 9f, 20.5f)
                close()
                moveTo(20f, 20.5f)
                curveTo(20f, 21.0523f, 19.5523f, 21.5f, 19f, 21.5f)
                curveTo(18.4477f, 21.5f, 18f, 21.0523f, 18f, 20.5f)
                curveTo(18f, 19.9477f, 18.4477f, 19.5f, 19f, 19.5f)
                curveTo(19.5523f, 19.5f, 20f, 19.9477f, 20f, 20.5f)
                close()
            }
        }.build()
    }

    val MapPin: ImageVector by lazy {
        ImageVector.Builder(
            name = "MapPin",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                stroke = SolidColor(Color.Black),
                strokeLineWidth = 2f,
                strokeLineCap = StrokeCap.Round,
                strokeLineJoin = StrokeJoin.Round,
            ) {
                moveTo(20f, 10f)
                curveTo(20f, 14.993f, 14.461f, 20.193f, 12.601f, 21.799f)
                curveTo(12.2563f, 22.067f, 11.7437f, 22.067f, 11.399f, 21.799f)
                curveTo(9.539f, 20.193f, 4f, 14.993f, 4f, 10f)
                curveTo(4f, 5.5817f, 7.5817f, 2f, 12f, 2f)
                curveTo(16.4183f, 2f, 20f, 5.5817f, 20f, 10f)
                close()
                moveTo(15f, 10f)
                curveTo(15f, 11.6569f, 13.6569f, 13f, 12f, 13f)
                curveTo(10.3431f, 13f, 9f, 11.6569f, 9f, 10f)
                curveTo(9f, 8.3431f, 10.3431f, 7f, 12f, 7f)
                curveTo(13.6569f, 7f, 15f, 8.3431f, 15f, 10f)
                close()
            }
        }.build()
    }

    val Truck: ImageVector by lazy {
        ImageVector.Builder(
            name = "Truck",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                stroke = SolidColor(Color.Black),
                strokeLineWidth = 2f,
                strokeLineCap = StrokeCap.Round,
                strokeLineJoin = StrokeJoin.Round,
            ) {
                moveTo(14f, 18f)
                lineTo(14f, 6f)
                curveTo(14f, 4.8954f, 13.1046f, 4f, 12f, 4f)
                lineTo(4f, 4f)
                curveTo(2.8954f, 4f, 2f, 4.8954f, 2f, 6f)
                lineTo(2f, 17f)
                curveTo(2f, 17.5523f, 2.4477f, 18f, 3f, 18f)
                lineTo(5f, 18f)
                moveTo(15f, 18f)
                lineTo(9f, 18f)
                moveTo(19f, 18f)
                lineTo(21f, 18f)
                curveTo(21.5523f, 18f, 22f, 17.5523f, 22f, 17f)
                lineTo(22f, 13.65f)
                curveTo(22f, 13.12f, 21.79f, 12.61f, 21.41f, 12.24f)
                lineTo(18.3f, 9.12f)
                curveTo(17.92f, 8.74f, 17.41f, 8.53f, 16.88f, 8.53f)
                lineTo(14f, 8.53f)
                moveTo(9f, 18f)
                curveTo(9f, 19.1046f, 8.1046f, 20f, 7f, 20f)
                curveTo(5.8954f, 20f, 5f, 19.1046f, 5f, 18f)
                curveTo(5f, 16.8954f, 5.8954f, 16f, 7f, 16f)
                curveTo(8.1046f, 16f, 9f, 16.8954f, 9f, 18f)
                close()
                moveTo(19f, 18f)
                curveTo(19f, 19.1046f, 18.1046f, 20f, 17f, 20f)
                curveTo(15.8954f, 20f, 15f, 19.1046f, 15f, 18f)
                curveTo(15f, 16.8954f, 15.8954f, 16f, 17f, 16f)
                curveTo(18.1046f, 16f, 19f, 16.8954f, 19f, 18f)
                close()
            }
        }.build()
    }

    val Trash2: ImageVector by lazy {
        ImageVector.Builder(
            name = "Trash2",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                stroke = SolidColor(Color.Black),
                strokeLineWidth = 2f,
                strokeLineCap = StrokeCap.Round,
                strokeLineJoin = StrokeJoin.Round,
            ) {
                moveTo(3f, 6f)
                lineTo(21f, 6f)
                moveTo(19f, 6f)
                lineTo(19f, 20f)
                curveTo(19f, 21.1046f, 18.1046f, 22f, 17f, 22f)
                lineTo(7f, 22f)
                curveTo(5.8954f, 22f, 5f, 21.1046f, 5f, 20f)
                lineTo(5f, 6f)
                moveTo(8f, 6f)
                lineTo(8f, 4f)
                curveTo(8f, 2.8954f, 8.8954f, 2f, 10f, 2f)
                lineTo(14f, 2f)
                curveTo(15.1046f, 2f, 16f, 2.8954f, 16f, 4f)
                lineTo(16f, 6f)
                moveTo(10f, 11f)
                lineTo(10f, 17f)
                moveTo(14f, 11f)
                lineTo(14f, 17f)
            }
        }.build()
    }

    val CreditCard: ImageVector by lazy {
        ImageVector.Builder(
            name = "CreditCard",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                stroke = SolidColor(Color.Black),
                strokeLineWidth = 2f,
                strokeLineCap = StrokeCap.Round,
                strokeLineJoin = StrokeJoin.Round,
            ) {
                moveTo(4f, 5f)
                lineTo(20f, 5f)
                curveTo(21.1046f, 5f, 22f, 5.8954f, 22f, 7f)
                lineTo(22f, 17f)
                curveTo(22f, 18.1046f, 21.1046f, 19f, 20f, 19f)
                lineTo(4f, 19f)
                curveTo(2.8954f, 19f, 2f, 18.1046f, 2f, 17f)
                lineTo(2f, 7f)
                curveTo(2f, 5.8954f, 2.8954f, 5f, 4f, 5f)
                close()
                moveTo(2f, 10f)
                lineTo(22f, 10f)
            }
        }.build()
    }

    val PackageCheck: ImageVector by lazy {
        ImageVector.Builder(
            name = "PackageCheck",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                stroke = SolidColor(Color.Black),
                strokeLineWidth = 2f,
                strokeLineCap = StrokeCap.Round,
                strokeLineJoin = StrokeJoin.Round,
            ) {
                moveTo(16f, 16f)
                lineTo(18f, 18f)
                lineTo(22f, 14f)
                moveTo(21f, 10f)
                lineTo(21f, 8f)
                curveTo(21f, 7.287f, 20.619f, 6.628f, 20f, 6.27f)
                lineTo(13f, 2.27f)
                curveTo(12.381f, 1.913f, 11.619f, 1.913f, 11f, 2.27f)
                lineTo(4f, 6.27f)
                curveTo(3.381f, 6.628f, 3f, 7.287f, 3f, 8f)
                lineTo(3f, 16f)
                curveTo(3f, 16.713f, 3.381f, 17.372f, 4f, 17.73f)
                lineTo(11f, 21.73f)
                curveTo(11.619f, 22.087f, 12.381f, 22.087f, 13f, 21.73f)
                lineTo(15f, 20.58f)
                moveTo(7.5f, 4.27f)
                lineTo(16.5f, 9.42f)
                moveTo(3.3f, 7f)
                lineTo(12f, 12f)
                lineTo(20.7f, 7f)
                moveTo(12f, 22f)
                lineTo(12f, 12f)
            }
        }.build()
    }

    val Circle: ImageVector by lazy {
        ImageVector.Builder(
            name = "Circle",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                stroke = SolidColor(Color.Black),
                strokeLineWidth = 2f,
                strokeLineCap = StrokeCap.Round,
                strokeLineJoin = StrokeJoin.Round,
            ) {
                moveTo(12f, 2f)
                curveTo(17.5228f, 2f, 22f, 6.4772f, 22f, 12f)
                curveTo(22f, 17.5228f, 17.5228f, 22f, 12f, 22f)
                curveTo(6.4772f, 22f, 2f, 17.5228f, 2f, 12f)
                curveTo(2f, 6.4772f, 6.4772f, 2f, 12f, 2f)
                close()
            }
        }.build()
    }

    val CheckCircle2: ImageVector by lazy {
        ImageVector.Builder(
            name = "CheckCircle2",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                stroke = SolidColor(Color.Black),
                strokeLineWidth = 2f,
                strokeLineCap = StrokeCap.Round,
                strokeLineJoin = StrokeJoin.Round,
            ) {
                moveTo(12f, 2f)
                curveTo(17.5228f, 2f, 22f, 6.4772f, 22f, 12f)
                curveTo(22f, 17.5228f, 17.5228f, 22f, 12f, 22f)
                curveTo(6.4772f, 22f, 2f, 17.5228f, 2f, 12f)
                curveTo(2f, 6.4772f, 6.4772f, 2f, 12f, 2f)
                close()
                moveTo(9f, 12f)
                lineTo(11f, 14f)
                lineTo(15f, 10f)
            }
        }.build()
    }

    val Sliders: ImageVector by lazy {
        ImageVector.Builder(
            name = "Sliders",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                stroke = SolidColor(Color.Black),
                strokeLineWidth = 2f,
                strokeLineCap = StrokeCap.Round,
                strokeLineJoin = StrokeJoin.Round,
            ) {
                moveTo(4f, 21f)
                lineTo(4f, 14f)
                moveTo(4f, 10f)
                lineTo(4f, 3f)
                moveTo(12f, 21f)
                lineTo(12f, 12f)
                moveTo(12f, 8f)
                lineTo(12f, 3f)
                moveTo(20f, 21f)
                lineTo(20f, 16f)
                moveTo(20f, 12f)
                lineTo(20f, 3f)
                moveTo(2f, 14f)
                lineTo(6f, 14f)
                moveTo(10f, 8f)
                lineTo(14f, 8f)
                moveTo(18f, 16f)
                lineTo(22f, 16f)
            }
        }.build()
    }

    val BookOpenCheck: ImageVector by lazy {
        ImageVector.Builder(
            name = "BookOpenCheck",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                stroke = SolidColor(Color.Black),
                strokeLineWidth = 2f,
                strokeLineCap = StrokeCap.Round,
                strokeLineJoin = StrokeJoin.Round,
            ) {
                moveTo(12f, 21f)
                lineTo(12f, 7f)
                moveTo(16f, 12f)
                lineTo(18f, 14f)
                lineTo(22f, 10f)
                moveTo(22f, 6f)
                lineTo(22f, 5f)
                curveTo(22f, 3.8954f, 21.1046f, 3f, 20f, 3f)
                lineTo(16f, 3f)
                curveTo(13.7909f, 3f, 12f, 4.7909f, 12f, 7f)
                curveTo(12f, 4.7909f, 10.2091f, 3f, 8f, 3f)
                lineTo(4f, 3f)
                curveTo(2.8954f, 3f, 2f, 3.8954f, 2f, 5f)
                lineTo(2f, 17f)
                curveTo(2f, 18.1046f, 2.8954f, 19f, 4f, 19f)
                lineTo(10f, 19f)
                curveTo(11.1046f, 19f, 12f, 19.8954f, 12f, 21f)
                curveTo(12f, 19.8954f, 12.8954f, 19f, 14f, 19f)
                lineTo(20f, 19f)
                curveTo(21.1046f, 19f, 22f, 18.1046f, 22f, 17f)
            }
        }.build()
    }

    val Bell: ImageVector by lazy {
        ImageVector.Builder(
            name = "Bell",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                stroke = SolidColor(Color.Black),
                strokeLineWidth = 2f,
                strokeLineCap = StrokeCap.Round,
                strokeLineJoin = StrokeJoin.Round,
            ) {
                moveTo(10.3f, 21f)
                curveTo(10.7f, 21.6f, 11.3f, 22f, 12f, 22f)
                curveTo(12.7f, 22f, 13.3f, 21.6f, 13.7f, 21f)
                moveTo(3.3f, 15.3f)
                curveTo(2.8f, 16f, 3.2f, 17.1f, 4f, 17.2f)
                curveTo(9.3f, 18.1f, 14.7f, 18.1f, 20f, 17.2f)
                curveTo(20.8f, 17.1f, 21.2f, 16f, 20.7f, 15.3f)
                curveTo(19.4f, 13.7f, 18f, 12f, 18f, 8f)
                curveTo(18f, 4.6863f, 15.3137f, 2f, 12f, 2f)
                curveTo(8.6863f, 2f, 6f, 4.6863f, 6f, 8f)
                curveTo(6f, 12f, 4.6f, 13.7f, 3.3f, 15.3f)
                close()
            }
        }.build()
    }

    val BookOpen: ImageVector by lazy {
        ImageVector.Builder(
            name = "BookOpen",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                stroke = SolidColor(Color.Black),
                strokeLineWidth = 2f,
                strokeLineCap = StrokeCap.Round,
                strokeLineJoin = StrokeJoin.Round,
            ) {
                moveTo(12f, 7f)
                lineTo(12f, 21f)
                moveTo(3f, 18f)
                curveTo(2.4477f, 18f, 2f, 17.5523f, 2f, 17f)
                lineTo(2f, 4f)
                curveTo(2f, 3.4477f, 2.4477f, 3f, 3f, 3f)
                lineTo(8f, 3f)
                curveTo(10.2091f, 3f, 12f, 4.7909f, 12f, 7f)
                curveTo(12f, 4.7909f, 13.7909f, 3f, 16f, 3f)
                lineTo(21f, 3f)
                curveTo(21.5523f, 3f, 22f, 3.4477f, 22f, 4f)
                lineTo(22f, 17f)
                curveTo(22f, 17.5523f, 21.5523f, 18f, 21f, 18f)
                lineTo(15f, 18f)
                curveTo(13.3431f, 18f, 12f, 19.3431f, 12f, 21f)
                curveTo(12f, 19.3431f, 10.6569f, 18f, 9f, 18f)
                close()
            }
        }.build()
    }

    val ChevronDown: ImageVector by lazy {
        ImageVector.Builder(
            name = "ChevronDown",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                stroke = SolidColor(Color.Black),
                strokeLineWidth = 2.2f,
                strokeLineCap = StrokeCap.Round,
                strokeLineJoin = StrokeJoin.Round,
            ) {
                moveTo(6f, 9f)
                lineTo(12f, 15f)
                lineTo(18f, 9f)
            }
        }.build()
    }

    val ChevronUp: ImageVector by lazy {
        ImageVector.Builder(
            name = "ChevronUp",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                stroke = SolidColor(Color.Black),
                strokeLineWidth = 2.2f,
                strokeLineCap = StrokeCap.Round,
                strokeLineJoin = StrokeJoin.Round,
            ) {
                moveTo(18f, 15f)
                lineTo(12f, 9f)
                lineTo(6f, 15f)
            }
        }.build()
    }

    val Eye: ImageVector by lazy {
        ImageVector.Builder(
            name = "Eye",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                stroke = SolidColor(Color.Black),
                strokeLineWidth = 2f,
                strokeLineCap = StrokeCap.Round,
                strokeLineJoin = StrokeJoin.Round,
            ) {
                moveTo(2f, 12f)
                curveTo(4.5f, 6.5f, 8f, 5f, 12f, 5f)
                curveTo(16f, 5f, 19.5f, 6.5f, 22f, 12f)
                curveTo(19.5f, 17.5f, 16f, 19f, 12f, 19f)
                curveTo(8f, 19f, 4.5f, 17.5f, 2f, 12f)
                close()
                moveTo(15f, 12f)
                curveTo(15f, 13.6569f, 13.6569f, 15f, 12f, 15f)
                curveTo(10.3431f, 15f, 9f, 13.6569f, 9f, 12f)
                curveTo(9f, 10.3431f, 10.3431f, 9f, 12f, 9f)
                curveTo(13.6569f, 9f, 15f, 10.3431f, 15f, 12f)
                close()
            }
        }.build()
    }

    val MessageSquarePlus: ImageVector by lazy {
        ImageVector.Builder(
            name = "MessageSquarePlus",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                stroke = SolidColor(Color.Black),
                strokeLineWidth = 2f,
                strokeLineCap = StrokeCap.Round,
                strokeLineJoin = StrokeJoin.Round,
            ) {
                moveTo(21f, 15f)
                curveTo(21f, 16.1046f, 20.1046f, 17f, 19f, 17f)
                lineTo(7f, 17f)
                lineTo(3f, 21f)
                lineTo(3f, 5f)
                curveTo(3f, 3.8954f, 3.8954f, 3f, 5f, 3f)
                lineTo(19f, 3f)
                curveTo(20.1046f, 3f, 21f, 3.8954f, 21f, 5f)
                close()
                moveTo(12f, 7f)
                lineTo(12f, 13f)
                moveTo(9f, 10f)
                lineTo(15f, 10f)
            }
        }.build()
    }

    val Send: ImageVector by lazy {
        ImageVector.Builder(
            name = "Send",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                stroke = SolidColor(Color.Black),
                strokeLineWidth = 2f,
                strokeLineCap = StrokeCap.Round,
                strokeLineJoin = StrokeJoin.Round,
            ) {
                moveTo(22f, 2f)
                lineTo(11f, 13f)
                moveTo(22f, 2f)
                lineTo(15f, 22f)
                lineTo(11f, 13f)
                lineTo(2f, 9f)
                close()
            }
        }.build()
    }

    val ThumbsUp: ImageVector by lazy {
        ImageVector.Builder(
            name = "ThumbsUp",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                stroke = SolidColor(Color.Black),
                strokeLineWidth = 2f,
                strokeLineCap = StrokeCap.Round,
                strokeLineJoin = StrokeJoin.Round,
            ) {
                moveTo(7f, 10f)
                lineTo(7f, 22f)
                moveTo(15f, 5.88f)
                lineTo(14f, 10f)
                lineTo(19.83f, 10f)
                curveTo(21.08f, 10f, 22.03f, 11.13f, 21.81f, 12.36f)
                lineTo(20.43f, 20.36f)
                curveTo(20.26f, 21.31f, 19.43f, 22f, 18.46f, 22f)
                lineTo(4f, 22f)
                curveTo(2.8954f, 22f, 2f, 21.1046f, 2f, 20f)
                lineTo(2f, 12f)
                curveTo(2f, 10.8954f, 2.8954f, 10f, 4f, 10f)
                lineTo(6.76f, 10f)
                curveTo(7.51f, 10f, 8.21f, 9.58f, 8.55f, 8.91f)
                lineTo(12f, 2f)
                curveTo(13.66f, 2f, 15f, 3.34f, 15f, 5f)
                close()
            }
        }.build()
    }

    val ThumbsDown: ImageVector by lazy {
        ImageVector.Builder(
            name = "ThumbsDown",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                stroke = SolidColor(Color.Black),
                strokeLineWidth = 2f,
                strokeLineCap = StrokeCap.Round,
                strokeLineJoin = StrokeJoin.Round,
            ) {
                moveTo(17f, 14f)
                lineTo(17f, 2f)
                moveTo(9f, 18.12f)
                lineTo(10f, 14f)
                lineTo(4.17f, 14f)
                curveTo(2.92f, 14f, 1.97f, 12.87f, 2.19f, 11.64f)
                lineTo(3.57f, 3.64f)
                curveTo(3.74f, 2.69f, 4.57f, 2f, 5.54f, 2f)
                lineTo(20f, 2f)
                curveTo(21.1046f, 2f, 22f, 2.8954f, 22f, 4f)
                lineTo(22f, 12f)
                curveTo(22f, 13.1046f, 21.1046f, 14f, 20f, 14f)
                lineTo(17.24f, 14f)
                curveTo(16.49f, 14f, 15.79f, 14.42f, 15.45f, 15.09f)
                lineTo(12f, 22f)
                curveTo(10.34f, 22f, 9f, 20.66f, 9f, 19f)
                close()
            }
        }.build()
    }
}
