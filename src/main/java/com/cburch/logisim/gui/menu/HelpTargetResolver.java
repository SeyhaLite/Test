/*
 * Logisim-evolution - digital logic design tool and simulator
 * Copyright by the Logisim-evolution developers
 *
 * https://github.com/logisim-evolution/
 *
 * This is free software released under GNU GPLv3 license
 */

package com.cburch.logisim.gui.menu;

import static com.cburch.logisim.gui.Strings.S;

import com.cburch.logisim.circuit.SubcircuitFactory;
import com.cburch.logisim.comp.ComponentFactory;
import com.cburch.logisim.proj.Project;
import com.cburch.logisim.tools.AddTool;
import com.cburch.logisim.tools.Library;
import com.cburch.logisim.tools.Tool;
import com.cburch.logisim.vhdl.base.VhdlEntity;
import java.util.Map;
import javax.swing.JMenuItem;

/** Resolves Logisim tools, component factories, and libraries to JavaHelp target IDs. */
public final class HelpTargetResolver {

  private static final Map<String, String> FACTORY_TARGETS =
      Map.ofEntries(
          // Wiring
          Map.entry("Splitter", "wiring_splitter"),
          Map.entry("Pin", "wiring_pin"),
          Map.entry("Probe", "wiring_probe"),
          Map.entry("Tunnel", "wiring_tunnel"),
          Map.entry("Pull Resistor", "wiring_pull"),
          Map.entry("Clock", "wiring_clock"),
          Map.entry("POR", "wiring_por"),
          Map.entry("Constant", "wiring_constant"),
          Map.entry("Power", "wiring_const01"),
          Map.entry("Ground", "wiring_const01"),
          Map.entry("NoConnect", "wiring_notconnect"),
          Map.entry("Transistor", "wiring_transist"),
          Map.entry("Transmission Gate", "wiring_transmis"),
          Map.entry("Bit Extender", "wiring_extender"),
          // Gates
          Map.entry("NOT Gate", "gates_not"),
          Map.entry("Buffer", "gates_buffer"),
          Map.entry("AND Gate", "gates_basic"),
          Map.entry("OR Gate", "gates_basic"),
          Map.entry("NAND Gate", "gates_basic"),
          Map.entry("NOR Gate", "gates_basic"),
          Map.entry("Odd Parity", "gates_basic"),
          Map.entry("Even Parity", "gates_basic"),
          Map.entry("XOR Gate", "gates_xor"),
          Map.entry("XNOR Gate", "gates_xor"),
          Map.entry("Controlled Buffer", "gates_controlled"),
          Map.entry("Controlled Inverter", "gates_controlled"),
          Map.entry("PLA", "gates_PLA"),
          // Plexers
          Map.entry("Multiplexer", "plexers_mux"),
          Map.entry("Demultiplexer", "plexers_demux"),
          Map.entry("Decoder", "plexers_decoder"),
          Map.entry("Priority Encoder", "plexers_priencod"),
          Map.entry("BitSelector", "plexers_selector"),
          // Arithmetic
          Map.entry("Adder", "arith_adder"),
          Map.entry("Subtractor", "arith_subtractor"),
          Map.entry("Multiplier", "arith_multiplier"),
          Map.entry("Divider", "arith_divider"),
          Map.entry("Negator", "arith_negator"),
          Map.entry("Comparator", "arith_comparator"),
          Map.entry("Shifter", "arith_shifter"),
          Map.entry("BitAdder", "arith_bitadder"),
          Map.entry("BitFinder", "arith_bitfinder"),
          // FPArithmetic
          Map.entry("FPAdder", "fparith_adder"),
          Map.entry("FPSubtractor", "fparith_subtractor"),
          Map.entry("FPMultiplier", "fparith_multiplier"),
          Map.entry("FPDivider", "fparith_divider"),
          Map.entry("FPNegator", "fparith_negator"),
          Map.entry("FPExponentiator", "fparith_exponentiator"),
          Map.entry("FPLogarithm", "fparith_logarithm"),
          Map.entry("FPSquareRoot", "fparith_squareroot"),
          Map.entry("FPAbsolute", "fparith_absolute"),
          Map.entry("FPComparator", "fparith_comparator"),
          Map.entry("FPMinMax", "fparith_minmax"),
          Map.entry("FPRound", "fparith_round"),
          Map.entry("FPTrigonometry", "fparith_trigonometry"),
          Map.entry("FPClassificator", "fparith_classificator"),
          Map.entry("FPToFP", "fparith_fpconverter"),
          Map.entry("FPToInt", "fparith_fptoint"),
          Map.entry("IntToFP", "fparith_inttofp"),
          // Memory
          Map.entry("D Flip-Flop", "mem_flipflops"),
          Map.entry("T Flip-Flop", "mem_flipflops"),
          Map.entry("J-K Flip-Flop", "mem_flipflops"),
          Map.entry("S-R Flip-Flop", "mem_flipflops"),
          Map.entry("Register", "mem_register"),
          Map.entry("Counter", "mem_counter"),
          Map.entry("Shift Register", "mem_shiftreg"),
          Map.entry("Random", "mem_random"),
          Map.entry("RAM", "mem_ram"),
          Map.entry("DualRAM", "mem_ram"),
          Map.entry("ROM", "mem_rom"),
          // I/O
          Map.entry("Button", "io_button"),
          Map.entry("Joystick", "io_joystick"),
          Map.entry("Keyboard", "io_keyboard"),
          Map.entry("LED", "io_led"),
          Map.entry("LedBar", "io_ledbar"),
          Map.entry("7-Segment Display", "io_7seg"),
          Map.entry("Hex Digit Display", "io_hexdig"),
          Map.entry("DotMatrix", "io_dotmat"),
          Map.entry("TTY", "io_tty"),
          Map.entry("Telnet", "io_telnet"),
          Map.entry("RealTimeClock", "io_realtimeclock"),
          Map.entry("MatrixKeypad", "io_matrixkeypad"),
          Map.entry("PortIO", "io_Port_IO"),
          Map.entry("ReptarLB", "io_Repetar"),
          Map.entry("RGB Video", "io_videorvb"),
          Map.entry("DipSwitch", "io_DIP"),
          Map.entry("RGBLED", "io_ledRGB"),
          // I/O Extra
          Map.entry("Switch", "ioex_switch"),
          Map.entry("Buzzer", "ioex_buzzer"),
          Map.entry("Slider", "ioex_slider"),
          Map.entry("Digital Oscilloscope", "ioex_digitalscope"),
          Map.entry("PlaRom", "ioex_plarom"),
          Map.entry("TwoWaySwitch", "ioex_twowayswitch"),
          Map.entry("TWOPINLED", "ioex_twopinled"),
          Map.entry("NE555", "ioex_ne555"),
          // TCL & HDL & Base
          Map.entry("TclConsoleReds", "tcl_reds_console"),
          Map.entry("TclGeneric", "tcl_generic"),
          Map.entry("VHDL Entity", "hdl-ip_vhdlcomp"),
          Map.entry("Text", "tutorial_text"));

  private static final Map<String, String> LIBRARY_TARGETS =
      Map.ofEntries(
          Map.entry("Base", "gui_toolsbar"),
          Map.entry("Wiring", "wiring"),
          Map.entry("Gates", "gates"),
          Map.entry("Plexers", "plexers"),
          Map.entry("Arithmetic", "arith"),
          Map.entry("FPArithmetic", "fparith"),
          Map.entry("Memory", "mem"),
          Map.entry("I/O", "io"),
          Map.entry("Input/Output-Extra", "ioex"),
          Map.entry("TTL", "ttl"),
          Map.entry("TCL", "tcl"),
          Map.entry("HDL-IP", "hdl-ip"),
          Map.entry("SoC", "soc"));

  private HelpTargetResolver() {}

  public static String resolveTarget(ComponentFactory factory) {
    if (factory == null) {
      return "libs";
    }
    if (factory instanceof SubcircuitFactory) {
      return "subcirc";
    }
    if (factory instanceof VhdlEntity) {
      return "hdl-ip_vhdlcomp";
    }
    final var name = factory.getName();
    if (name != null) {
      final var target = FACTORY_TARGETS.get(name);
      if (target != null) {
        return target;
      }
      if (name.startsWith("74")) {
        return "ttl";
      }
    }
    return "libs";
  }

  public static String resolveTarget(Tool tool) {
    if (tool == null) {
      return "guide";
    }
    if (tool instanceof AddTool addTool) {
      return resolveTarget(addTool.getFactory());
    }
    final var name = tool.getName();
    if ("Wiring Tool".equals(name)) {
      return "tutorial_wires";
    }
    if ("Text Tool".equals(name)) {
      return "tutorial_text";
    }
    if (name != null && (name.contains("Poke") || name.contains("Edit") || name.contains("Select") || name.contains("Menu"))) {
      return "gui_toolsbar";
    }
    return "gui_toolsbar";
  }

  public static String resolveTarget(Library lib) {
    if (lib == null) {
      return "libs";
    }
    final var target = LIBRARY_TARGETS.get(lib.getName());
    return target != null ? target : "libs";
  }

  public static JMenuItem createHelpItem(Project proj, String displayName, String targetId) {
    final var label = (displayName != null && !displayName.isBlank())
        ? S.get("helpOpenDocsItem", displayName)
        : S.get("helpOpenGuideDocsItem");
    final var item = new JMenuItem(label);
    item.addActionListener(e -> MenuHelp.openHelp(proj, targetId));
    return item;
  }

  public static JMenuItem createHelpItemForFactory(Project proj, ComponentFactory factory) {
    final var name = factory != null ? factory.getDisplayName() : null;
    return createHelpItem(proj, name, resolveTarget(factory));
  }

  public static JMenuItem createHelpItemForTool(Project proj, Tool tool) {
    final var name = tool != null ? tool.getDisplayName() : null;
    return createHelpItem(proj, name, resolveTarget(tool));
  }

  public static JMenuItem createHelpItemForLibrary(Project proj, Library lib) {
    final var name = lib != null ? lib.getDisplayName() : null;
    return createHelpItem(proj, name, resolveTarget(lib));
  }
}
