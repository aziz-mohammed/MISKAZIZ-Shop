package ENSAJ.service_produit;

import ENSAJ.service_produit.Model.Produit;
import ENSAJ.service_produit.Repository.ProduitRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.stereotype.Component;

@Component
public class DataInitializer {

    @Bean
    public CommandLineRunner loadData(ProduitRepository repository) {
        return args -> {
            repository.deleteAll();
            
            // Format: {ID, Libelle, Description, Prix, ImageURL}
            // Using loremflickr with lock=? to ensure static images that don't change on refresh
            // Keywords are refined for better accuracy
            String[][] animals = {
                {"PET001", "Golden Retriever", "Chien loyal et amical", "5000", "https://loremflickr.com/500/400/goldenretriever,dog?lock=1"},
                {"PET002", "Chat Siamois", "Chat élégant et affectueux", "3000", "https://loremflickr.com/500/400/siamese,cat?lock=2"},
                {"PET003", "Perroquet Ara", "Grand perroquet coloré", "15000", "https://loremflickr.com/500/400/parrot,bird?lock=3"},
                {"PET004", "Lapin Nain", "Petit lapin adorable", "400", "https://loremflickr.com/500/400/rabbit,bunny?lock=4"},
                {"PET005", "Hamster Doré", "Petit rongeur actif", "100", "https://loremflickr.com/500/400/hamster?lock=5"},
                {"PET006", "Husky Sibérien", "Chien énergique et beau", "6000", "https://loremflickr.com/500/400/husky,dog?lock=6"},
                {"PET007", "Maine Coon", "Chat géant et doux", "4500", "https://loremflickr.com/500/400/mainecoon,cat?lock=7"},
                {"PET008", "Canari Jaune", "Oiseau chanteur", "200", "https://loremflickr.com/500/400/canary,bird?lock=8"},
                {"PET009", "Tortue de Terre", "Reptile calme", "800", "https://loremflickr.com/500/400/turtle?lock=9"},
                {"PET010", "Poisson Rouge", "Classique d'aquarium", "50", "https://loremflickr.com/500/400/goldfish?lock=10"},
                {"PET011", "Labrador Chocolat", "Chien joueur", "5500", "https://loremflickr.com/500/400/labrador,dog?lock=11"},
                {"PET012", "Persan", "Chat à poil long", "3500", "https://loremflickr.com/500/400/persian,cat?lock=12"},
                {"PET013", "Cochon d'Inde", "Rongeur sociable", "250", "https://loremflickr.com/500/400/guineapig?lock=13"},
                {"PET014", "Gerbille", "Petit rongeur curieux", "150", "https://loremflickr.com/500/400/rodent?lock=14"},
                {"PET015", "Chinchilla", "Fourrure très douce", "1200", "https://loremflickr.com/500/400/chinchilla?lock=15"},
                {"PET016", "Bulldog Français", "Petit chien musclé", "7000", "https://loremflickr.com/500/400/bulldog,dog?lock=16"},
                {"PET017", "Sphynx", "Chat sans poils", "8000", "https://loremflickr.com/500/400/sphynx,cat?lock=17"},
                {"PET018", "Perruche Ondulée", "Petit oiseau bavard", "150", "https://loremflickr.com/500/400/parakeet?lock=18"},
                {"PET019", "Iguane Vert", "Reptile impressionnant", "2000", "https://loremflickr.com/500/400/iguana?lock=19"},
                {"PET020", "Beta Combattant", "Poisson coloré", "80", "https://loremflickr.com/500/400/betta,fish?lock=20"},
                {"PET021", "Berger Allemand", "Chien de garde intelligent", "6000", "https://loremflickr.com/500/400/germanshepherd,dog?lock=21"},
                {"PET022", "Bengal", "Chat au look sauvage", "5000", "https://loremflickr.com/500/400/bengal,cat?lock=22"},
                {"PET023", "Furet", "Mustélidé joueur", "900", "https://loremflickr.com/500/400/ferret?lock=23"},
                {"PET024", "Souris Blanche", "Petit animal de compagnie", "40", "https://loremflickr.com/500/400/mouse?lock=24"},
                {"PET025", "Rat Domestique", "Rongeur très intelligent", "60", "https://loremflickr.com/500/400/rat?lock=25"},
                {"PET026", "Beagle", "Chien de chasse joyeux", "4500", "https://loremflickr.com/500/400/beagle,dog?lock=26"},
                {"PET027", "Ragdoll", "Chat poupée de chiffon", "4000", "https://loremflickr.com/500/400/ragdoll,cat?lock=27"},
                {"PET028", "Calopsitte", "Oiseau à crête", "400", "https://loremflickr.com/500/400/cockatiel?lock=28"},
                {"PET029", "Gecko Léopard", "Lézard facile à vivre", "600", "https://loremflickr.com/500/400/gecko?lock=29"},
                {"PET030", "Guppy", "Poisson tropical", "30", "https://loremflickr.com/500/400/guppy,fish?lock=30"},
                {"PET031", "Caniche Royal", "Chien élégant", "8000", "https://loremflickr.com/500/400/poodle,dog?lock=31"},
                {"PET032", "British Shorthair", "Chat tout rond", "3800", "https://loremflickr.com/500/400/britishshorthair,cat?lock=32"},
                {"PET033", "Octodon", "Rongeur chilien", "300", "https://loremflickr.com/500/400/rodent?lock=33"},
                {"PET034", "Écureuil de Corée", "Petit écureuil vif", "500", "https://loremflickr.com/500/400/squirrel?lock=34"},
                {"PET035", "Serpent des Blés", "Serpent pour débutant", "700", "https://loremflickr.com/500/400/snake?lock=35"},
                {"PET036", "Chihuahua", "Le plus petit chien", "3000", "https://loremflickr.com/500/400/chihuahua,dog?lock=36"},
                {"PET037", "Chartreux", "Chat gris aux yeux or", "3200", "https://loremflickr.com/500/400/chartreux,cat?lock=37"},
                {"PET038", "Inséparables", "Oiseaux vivants en couple", "350", "https://loremflickr.com/500/400/lovebird?lock=38"},
                {"PET039", "Axolotl", "Salamandre aquatique", "250", "https://loremflickr.com/500/400/axolotl?lock=39"},
                {"PET040", "Discus", "Poisson majestueux", "500", "https://loremflickr.com/500/400/discus,fish?lock=40"},
                {"PET041", "Border Collie", "Chien de berger vif", "5500", "https://loremflickr.com/500/400/bordercollie,dog?lock=41"},
                {"PET042", "Sacré de Birmanie", "Chat aux yeux bleus", "4200", "https://loremflickr.com/500/400/birman,cat?lock=42"},
                {"PET043", "Kakatoès", "Perroquet affectueux", "18000", "https://loremflickr.com/500/400/cockatoo?lock=43"},
                {"PET044", "Dalmatien", "Chien tacheté", "5000", "https://loremflickr.com/500/400/dalmatian,dog?lock=44"},
                {"PET045", "Abyssin", "Chat au look puma", "3600", "https://loremflickr.com/500/400/abyssinian,cat?lock=45"},
                {"PET046", "Gris du Gabon", "Parleur incroyable", "20000", "https://loremflickr.com/500/400/africangrey,parrot?lock=46"},
                {"PET047", "Shar Pei", "Chien aux plis", "6500", "https://loremflickr.com/500/400/sharpei,dog?lock=47"},
                {"PET048", "Norvégien", "Chat des forêts", "4000", "https://loremflickr.com/500/400/norwegianforest,cat?lock=48"},
                {"PET049", "Carpe Koï", "Poisson de bassin", "1000", "https://loremflickr.com/500/400/koi,fish?lock=49"},
                {"PET050", "Poney Shetland", "Petit cheval mignon", "10000", "https://loremflickr.com/500/400/pony,horse?lock=50"}
            };

            for (String[] animal : animals) {
                repository.save(Produit.builder()
                        .id(animal[0])
                        .libelle(animal[1])
                        .description(animal[2])
                        .prix(Double.parseDouble(animal[3]))
                        .image(animal[4])
                        .build());
            }

            System.out.println("Données initialisées (Clean & Seed) avec Images Statiques - MISKAZIZ PetShop 🐾");
        };
    }
}
