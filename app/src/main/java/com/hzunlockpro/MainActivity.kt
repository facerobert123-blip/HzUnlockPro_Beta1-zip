package com.hzunlockpro

import android.app.Activity
import android.hardware.display.DisplayManager
import android.os.Bundle
import android.view.Display
import android.view.Gravity
import android.view.ViewGroup
import android.widget.Button
import android.widget.LinearLayout
import android.widget.ScrollView
import android.widget.TextView
import java.util.Locale

class MainActivity : Activity() {
    private lateinit var displayManager: DisplayManager
    private lateinit var report: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        displayManager = getSystemService(DISPLAY_SERVICE) as DisplayManager

        val page = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(24, 34, 24, 24)
            setBackgroundColor(0xFF101216.toInt())
        }

        val title = TextView(this).apply {
            text = "HzUnlock Pro"
            textSize = 28f
            setTextColor(0xFFFFFFFF.toInt())
        }
        val subtitle = TextView(this).apply {
            text = "BETA 1 • Diagnóstico de telas"
            textSize = 14f
            setTextColor(0xFFB8C0CC.toInt())
            setPadding(0, 6, 0, 22)
        }

        val refresh = Button(this).apply {
            text = "ATUALIZAR DETECÇÃO"
            setOnClickListener { updateReport() }
        }

        report = TextView(this).apply {
            textSize = 15f
            setTextColor(0xFFE7EAF0.toInt())
            setPadding(0, 22, 0, 12)
        }

        val note = TextView(this).apply {
            text = "Nota: esta versão apenas identifica os modos que o Android informa. " +
                "Ela ainda não força 120 Hz. No espelhamento USB-C/HDMI, a taxa efetiva " +
                "também depende do firmware Samsung, do hub e do monitor."
            textSize = 13f
            setTextColor(0xFFFFD18A.toInt())
            setPadding(0, 18, 0, 0)
        }

        page.addView(title)
        page.addView(subtitle)
        page.addView(refresh)
        page.addView(report, LinearLayout.LayoutParams(
            ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT
        ))
        page.addView(note)

        val scroll = ScrollView(this).apply { addView(page) }
        setContentView(scroll)
        updateReport()
    }

    private fun updateReport() {
        val displays = displayManager.displays
        val output = StringBuilder()
        output.append("Telas detectadas: ${displays.size}\n\n")

        if (displays.isEmpty()) {
            output.append("O Android não informou telas disponíveis.")
        }

        displays.forEachIndexed { index, display ->
            output.append("TELA ${index + 1}\n")
            output.append("Nome: ${display.name}\n")
            output.append("ID: ${display.displayId}\n")
            output.append("Estado: ${stateName(display.state)}\n")
            output.append("Modo atual: ${display.mode.physicalWidth} × " +
                "${display.mode.physicalHeight} @ " +
                "${String.format(Locale.US, "%.2f", display.mode.refreshRate)} Hz\n")

            val modes = display.supportedModes
            output.append("Modos reportados pelo Android:\n")
            modes.sortedWith(compareBy<Display.Mode> { it.physicalWidth }
                .thenBy { it.physicalHeight }
                .thenBy { it.refreshRate })
                .forEach { mode ->
                    output.append(" • ${mode.physicalWidth} × ${mode.physicalHeight} @ " +
                        "${String.format(Locale.US, "%.2f", mode.refreshRate)} Hz")
                    if (mode.modeId == display.mode.modeId) output.append("  (ATUAL)")
                    output.append("\n")
                }
            output.append("\n")
        }

        output.append("Próxima etapa: comparar os modos reportados com a taxa real " +
            "recebida pelo monitor e avaliar os métodos compatíveis com o firmware.")
        report.text = output.toString()
    }

    private fun stateName(state: Int): String = when (state) {
        Display.STATE_ON -> "Ligada"
        Display.STATE_OFF -> "Desligada"
        Display.STATE_DOZE -> "Modo repouso"
        Display.STATE_DOZE_SUSPEND -> "Repouso suspenso"
        Display.STATE_UNKNOWN -> "Desconhecido"
        else -> "Estado $state"
    }
}
