package com.config;

import com.entity.ComponentCategory;
import com.entity.KeyboardPart;
import com.repository.ComponentCategoryRepository;
import com.repository.KeyboardPartRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.time.LocalDate;

@Component
public class DataSeeding implements CommandLineRunner {

    private final ComponentCategoryRepository categoryRepository;
    private final KeyboardPartRepository partRepository;

    public DataSeeding(ComponentCategoryRepository categoryRepository, KeyboardPartRepository partRepository) {
        this.categoryRepository = categoryRepository;
        this.partRepository = partRepository;
    }

    @Override
    public void run(String... args) throws Exception {
        if (categoryRepository.count() == 0) {
            // Create categories
            ComponentCategory switchCategory = new ComponentCategory();
            switchCategory.setName("Tactile Switch");
            switchCategory.setDescription("Công tắc có phản hồi chiêu động lực (Tactile)");
            switchCategory = categoryRepository.save(switchCategory);

            ComponentCategory linearCategory = new ComponentCategory();
            linearCategory.setName("Linear Switch");
            linearCategory.setDescription("Công tắc tuyến tính, êm ái, không có phản hồi");
            linearCategory = categoryRepository.save(linearCategory);

            ComponentCategory caseCategory = new ComponentCategory();
            caseCategory.setName("Case/Kit");
            caseCategory.setDescription("Vỏ bàn phím và các kit hoàn chỉnh");
            caseCategory = categoryRepository.save(caseCategory);

            ComponentCategory keycapCategory = new ComponentCategory();
            keycapCategory.setName("Keycap");
            keycapCategory.setDescription("Nắp phím cho bàn phím cơ");
            keycapCategory = categoryRepository.save(keycapCategory);

            ComponentCategory pcbCategory = new ComponentCategory();
            pcbCategory.setName("PCB");
            pcbCategory.setDescription("Mạch điều khiển cho bàn phím");
            pcbCategory = categoryRepository.save(pcbCategory);

            // Add KeyboardParts for Tactile Switch
            KeyboardPart part1 = new KeyboardPart();
            part1.setPartName("Holy Panda V3");
            part1.setManufacturer("Invyr");
            part1.setPrice(5.50);
            part1.setReleaseDate(LocalDate.of(2022, 6, 15));
            part1.setCategory(switchCategory);
            part1.setInStock(true);
            part1.setPartImage("holy_panda_v3.jpg");
            partRepository.save(part1);

            KeyboardPart part2 = new KeyboardPart();
            part2.setPartName("Boba U4T");
            part2.setManufacturer("TTC");
            part2.setPrice(4.20);
            part2.setReleaseDate(LocalDate.of(2021, 11, 20));
            part2.setCategory(switchCategory);
            part2.setInStock(true);
            part2.setPartImage("boba_u4t.jpg");
            partRepository.save(part2);

            KeyboardPart part3 = new KeyboardPart();
            part3.setPartName("Durock Shark");
            part3.setManufacturer("Durock");
            part3.setPrice(3.99);
            part3.setReleaseDate(LocalDate.of(2022, 3, 10));
            part3.setCategory(switchCategory);
            part3.setInStock(true);
            part3.setPartImage("durock_shark.jpg");
            partRepository.save(part3);

            KeyboardPart part4 = new KeyboardPart();
            part4.setPartName("Gateron Brown Pro");
            part4.setManufacturer("Gateron");
            part4.setPrice(2.50);
            part4.setReleaseDate(LocalDate.of(2021, 8, 5));
            part4.setCategory(switchCategory);
            part4.setInStock(true);
            part4.setPartImage("gateron_brown.jpg");
            partRepository.save(part4);

            // Add KeyboardParts for Linear Switch
            KeyboardPart part5 = new KeyboardPart();
            part5.setPartName("Creams");
            part5.setManufacturer("Durock");
            part5.setPrice(4.50);
            part5.setReleaseDate(LocalDate.of(2020, 12, 1));
            part5.setCategory(linearCategory);
            part5.setInStock(true);
            part5.setPartImage("creams.jpg");
            partRepository.save(part5);

            KeyboardPart part6 = new KeyboardPart();
            part6.setPartName("Gateron Black V2");
            part6.setManufacturer("Gateron");
            part6.setPrice(3.00);
            part6.setReleaseDate(LocalDate.of(2022, 1, 15));
            part6.setCategory(linearCategory);
            part6.setInStock(true);
            part6.setPartImage("gateron_black_v2.jpg");
            partRepository.save(part6);

            KeyboardPart part7 = new KeyboardPart();
            part7.setPartName("Ink V2 Black");
            part7.setManufacturer("Pen");
            part7.setPrice(5.99);
            part7.setReleaseDate(LocalDate.of(2022, 5, 20));
            part7.setCategory(linearCategory);
            part7.setInStock(true);
            part7.setPartImage("ink_v2_black.jpg");
            partRepository.save(part7);

            KeyboardPart part8 = new KeyboardPart();
            part8.setPartName("SP-Star Meteor");
            part8.setManufacturer("SP-Star");
            part8.setPrice(4.80);
            part8.setReleaseDate(LocalDate.of(2022, 7, 10));
            part8.setCategory(linearCategory);
            part8.setInStock(false);
            part8.setPartImage("sp_star_meteor.jpg");
            partRepository.save(part8);

            // Add KeyboardParts for Case/Kit
            KeyboardPart part9 = new KeyboardPart();
            part9.setPartName("NK87 Entry Edition");
            part9.setManufacturer("Novelkeys");
            part9.setPrice(89.99);
            part9.setReleaseDate(LocalDate.of(2021, 9, 1));
            part9.setCategory(caseCategory);
            part9.setInStock(true);
            part9.setPartImage("nk87_entry.jpg");
            partRepository.save(part9);

            KeyboardPart part10 = new KeyboardPart();
            part10.setPartName("Cyberboard Anodized");
            part10.setManufacturer("Cyberboard");
            part10.setPrice(199.99);
            part10.setReleaseDate(LocalDate.of(2022, 2, 28));
            part10.setCategory(caseCategory);
            part10.setInStock(true);
            part10.setPartImage("cyberboard_anodized.jpg");
            partRepository.save(part10);

            KeyboardPart part11 = new KeyboardPart();
            part11.setPartName("Nebula65 Kit");
            part11.setManufacturer("Nebula");
            part11.setPrice(149.99);
            part11.setReleaseDate(LocalDate.of(2022, 4, 12));
            part11.setCategory(caseCategory);
            part11.setInStock(true);
            part11.setPartImage("nebula65_kit.jpg");
            partRepository.save(part11);

            KeyboardPart part12 = new KeyboardPart();
            part12.setPartName("GMMK Pro Barebones");
            part12.setManufacturer("Glorious");
            part12.setPrice(169.99);
            part12.setReleaseDate(LocalDate.of(2021, 10, 15));
            part12.setCategory(caseCategory);
            part12.setInStock(true);
            part12.setPartImage("gmmk_pro.jpg");
            partRepository.save(part12);

            // Add KeyboardParts for Keycap
            KeyboardPart part13 = new KeyboardPart();
            part13.setPartName("GMK Minimal");
            part13.setManufacturer("GMK");
            part13.setPrice(135.00);
            part13.setReleaseDate(LocalDate.of(2022, 3, 5));
            part13.setCategory(keycapCategory);
            part13.setInStock(true);
            part13.setPartImage("gmk_minimal.jpg");
            partRepository.save(part13);

            KeyboardPart part14 = new KeyboardPart();
            part14.setPartName("KAT Refined");
            part14.setManufacturer("KAT");
            part14.setPrice(155.00);
            part14.setReleaseDate(LocalDate.of(2022, 1, 20));
            part14.setCategory(keycapCategory);
            part14.setInStock(true);
            part14.setPartImage("kat_refined.jpg");
            partRepository.save(part14);

            KeyboardPart part15 = new KeyboardPart();
            part15.setPartName("SA Oblivion");
            part15.setManufacturer("SA");
            part15.setPrice(165.00);
            part15.setReleaseDate(LocalDate.of(2021, 12, 10));
            part15.setCategory(keycapCategory);
            part15.setInStock(false);
            part15.setPartImage("sa_oblivion.jpg");
            partRepository.save(part15);

            KeyboardPart part16 = new KeyboardPart();
            part16.setPartName("DSA Dolch");
            part16.setManufacturer("DSA");
            part16.setPrice(125.00);
            part16.setReleaseDate(LocalDate.of(2022, 6, 1));
            part16.setCategory(keycapCategory);
            part16.setInStock(true);
            part16.setPartImage("dsa_dolch.jpg");
            partRepository.save(part16);

            // Add KeyboardParts for PCB
            KeyboardPart part17 = new KeyboardPart();
            part17.setPartName("DZ65 RGB v3");
            part17.setManufacturer("DZ");
            part17.setPrice(89.99);
            part17.setReleaseDate(LocalDate.of(2022, 5, 15));
            part17.setCategory(pcbCategory);
            part17.setInStock(true);
            part17.setPartImage("dz65_rgb_v3.jpg");
            partRepository.save(part17);

            KeyboardPart part18 = new KeyboardPart();
            part18.setPartName("Canoe2 PCB");
            part18.setManufacturer("Canoe");
            part18.setPrice(79.99);
            part18.setReleaseDate(LocalDate.of(2021, 11, 25));
            part18.setCategory(pcbCategory);
            part18.setInStock(true);
            part18.setPartImage("canoe2_pcb.jpg");
            partRepository.save(part18);

            KeyboardPart part19 = new KeyboardPart();
            part19.setPartName("Melody96 PCB");
            part19.setManufacturer("Melody");
            part19.setPrice(99.99);
            part19.setReleaseDate(LocalDate.of(2022, 2, 10));
            part19.setCategory(pcbCategory);
            part19.setInStock(true);
            part19.setPartImage("melody96_pcb.jpg");
            partRepository.save(part19);

            KeyboardPart part20 = new KeyboardPart();
            part20.setPartName("La Vie PCB");
            part20.setManufacturer("La Vie");
            part20.setPrice(69.99);
            part20.setReleaseDate(LocalDate.of(2021, 9, 20));
            part20.setCategory(pcbCategory);
            part20.setInStock(true);
            part20.setPartImage("la_vie_pcb.jpg");
            partRepository.save(part20);

            System.out.println("Database seeding completed successfully!");
        }
    }
}

