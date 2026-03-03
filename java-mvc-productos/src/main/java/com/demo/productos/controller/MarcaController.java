package com.demo.productos.controller;

import com.demo.productos.model.Marca;
import com.demo.productos.service.MarcaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import javax.validation.Valid;
import java.util.List;

@Controller
@RequestMapping("/marcas")
public class MarcaController {

    @Autowired
    private MarcaService marcaService;

    // Mostrar todos los productos
    @GetMapping({"", "/"})
    public String listarMarcas(Model model) {
        List<Marca> marcas = marcaService.listarTodasLasMarcas();
        model.addAttribute("marcas", marcas);
        return "listar-marcas";
    }

    // Formular para crear un nuevo producto
    @GetMapping("/nueva")
    public String mostrarFormularioNuevaMarca(Model model) {
        model.addAttribute("marca", new Marca());
        return "crear-marca";
    }

    // Guardar nueva marca
    @PostMapping("/guardar")
    public String guardarMarca(@Valid @ModelAttribute("marca")  Marca marca,
                               BindingResult result,
                               RedirectAttributes redirectAttributes) {
        if (result.hasErrors()) {
            return "crear-marca";
        }

        marcaService.guardarMarca(marca);
        redirectAttributes.addFlashAttribute("message", "Marca guardado exitosamente");
        return "redirect:/marcas";
    }

    // Formulario para editar una marca existente
    @GetMapping("/editar/{id}")
    public String mostrarFormularioEditarMarca(@PathVariable Long id, Model model) {
        Marca marca = marcaService.obtenerMarcaPorId(id);
        model.addAttribute("marca", marca);
        return "editar-marca";
    }

    // Actualizar una marca existente
    @PostMapping("/actualizar/{id}")
    public String actualizarMarca(@PathVariable Long id,
                                  @Valid @ModelAttribute("marca")  Marca marca,
                                  BindingResult bindingResult,
                                  RedirectAttributes redirectAttributes) {
        if (bindingResult.hasErrors()) {
            return "editar-marca";
        }

        marca.setId(id);
        marcaService.guardarMarca(marca);
        redirectAttributes.addFlashAttribute("message", "Marca actualizado exitosamente");
        return "redirect:/marcas";
    }

    // Eliminar una marca
    @GetMapping("/eliminar/{id}")
    public String eliminarMarca(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        marcaService.eliminarMarca(id);
        redirectAttributes.addFlashAttribute("message", "Marca eliminado exitosamente");
        return "redirect:/marcas";
    }

    // Buscar marcas por nombre
    @GetMapping("/buscar")
    public String buscarMarcas(@RequestParam(required = false) String nombre, Model model) {
        List<Marca> marcas;

        if(nombre != null && !nombre.isEmpty()) {
            marcas = marcaService.buscarMarcasPorNombre(nombre);
            model.addAttribute("nombreMarcaBusqueda", nombre);
        }else {
            marcas = marcaService.listarTodasLasMarcas();
        }

        model.addAttribute("marcas", marcas);
        return "listar-marcas";
    }





}
