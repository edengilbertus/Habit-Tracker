package com.carthigan.kimi.ui.theme

import androidx.compose.material.icons.materialIcon
import androidx.compose.material.icons.materialPath
import androidx.compose.ui.graphics.vector.ImageVector

val BarChart: ImageVector
    get() {
        if (_barChart != null) {
            return _barChart!!
        }
        _barChart = materialIcon(name = "Outlined.BarChart") {
            materialPath {
                moveTo(5.0f, 9.2f)
                horizontalLineTo(8.0f)
                verticalLineTo(19.0f)
                horizontalLineTo(5.0f)
                verticalLineTo(9.2f)
                close()
                moveTo(10.6f, 5.0f)
                horizontalLineTo(13.4f)
                verticalLineTo(19.0f)
                horizontalLineTo(10.6f)
                verticalLineTo(5.0f)
                close()
                moveTo(16.0f, 13.0f)
                horizontalLineTo(19.0f)
                verticalLineTo(19.0f)
                horizontalLineTo(16.0f)
                verticalLineTo(13.0f)
                close()
            }
        }
        return _barChart!!
    }

private var _barChart: ImageVector? = null
