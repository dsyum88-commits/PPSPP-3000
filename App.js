import React, { useState } from "react";
import {
  View,
  Text,
  StyleSheet,
  ScrollView,
  TouchableOpacity,
  StatusBar,
} from "react-native";
import * as DocumentPicker from "expo-document-picker";

const categories = [
  { name: "Users", icon: "👤", items: ["User Profile", "Guest"] },
  { name: "Settings", icon: "⚙️", items: ["System Settings", "Theme", "Date & Time"] },
  { name: "Photo", icon: "🖼️", items: ["Memory Stick", "Photo Viewer"] },
  { name: "Music", icon: "🎵", items: ["Memory Stick", "Music Player"] },
  { name: "Video", icon: "🎬", items: ["Memory Stick", "Video Player"] },
  { name: "Game", icon: "🎮", items: ["Memory Stick", "Load Game", "PPSSPP"] },
  { name: "Network", icon: "🌐", items: ["Internet Browser", "Network Settings"] },
];

export default function App() {
  const [selectedCategory, setSelectedCategory] = useState(5);
  const [selectedItem, setSelectedItem] = useState(0);
  const [gameName, setGameName] = useState("No game selected");

  const currentCategory = categories[selectedCategory];

  const selectCategory = (index) => {
    setSelectedCategory(index);
    setSelectedItem(0);
  };

  const selectGame = async () => {
    try {
      const result = await DocumentPicker.getDocumentAsync({
        type: [
          "application/octet-stream",
          "*/*",
        ],
        copyToCacheDirectory: true,
        multiple: false,
      });

      if (!result.canceled && result.assets?.length > 0) {
        const file = result.assets[0];

        const name = file.name || "Selected Game";
        const extension = name.split(".").pop().toLowerCase();

        if (extension === "iso" || extension === "cso") {
          setGameName(name);
        } else {
          setGameName("Please select an ISO or CSO file");
        }
      }
    } catch (error) {
      setGameName("Unable to select game");
    }
  };

  return (
    <View style={styles.container}>
      <StatusBar hidden />

      {/* PSP XMB Category Bar */}
      <View style={styles.categoryBar}>
        <ScrollView
          horizontal
          showsHorizontalScrollIndicator={false}
          contentContainerStyle={styles.categoryScroll}
        >
          {categories.map((category, index) => (
            <TouchableOpacity
              key={category.name}
              style={[
                styles.category,
                selectedCategory === index && styles.selectedCategory,
              ]}
              onPress={() => selectCategory(index)}
            >
              <Text style={styles.categoryIcon}>{category.icon}</Text>
              <Text style={styles.categoryName}>{category.name}</Text>
            </TouchableOpacity>
          ))}
        </ScrollView>
      </View>

      {/* XMB Items */}
      <View style={styles.itemContainer}>
        {currentCategory.items.map((item, index) => (
          <TouchableOpacity
            key={item}
            style={[
              styles.item,
              selectedItem === index && styles.selectedItem,
            ]}
            onPress={() => setSelectedItem(index)}
          >
            <Text style={styles.itemText}>{item}</Text>
          </TouchableOpacity>
        ))}

        {/* Game selection */}
        {currentCategory.name === "Game" && (
          <TouchableOpacity
            style={styles.gameButton}
            onPress={selectGame}
          >
            <Text style={styles.gameButtonText}>
              📀 Select ISO / CSO Game
            </Text>
          </TouchableOpacity>
        )}
      </View>

      {/* Selected Game */}
      <View style={styles.bottomBar}>
        <Text style={styles.gameLabel}>GAME</Text>
        <Text style={styles.gameName}>{gameName}</Text>
        <Text style={styles.footerText}>PSP-3000 XMB</Text>
      </View>
    </View>
  );
}

const styles = StyleSheet.create({
  container: {
    flex: 1,
    backgroundColor: "#0879C9",
  },

  categoryBar: {
    marginTop: 50,
    height: 100,
  },

  categoryScroll: {
    alignItems: "center",
    paddingHorizontal: 10,
  },

  category: {
    width: 90,
    height: 85,
    alignItems: "center",
    justifyContent: "center",
    marginHorizontal: 4,
    borderRadius: 15,
  },

  selectedCategory: {
    backgroundColor: "rgba(255,255,255,0.20)",
    transform: [{ scale: 1.08 }],
  },

  categoryIcon: {
    fontSize: 32,
    color: "white",
  },

  categoryName: {
    color: "white",
    fontSize: 13,
    marginTop: 5,
  },

  itemContainer: {
    marginTop: 30,
    paddingLeft: 20,
  },

  item: {
    height: 55,
    justifyContent: "center",
    paddingHorizontal: 20,
    marginBottom: 5,
    borderRadius: 10,
  },

  selectedItem: {
    backgroundColor: "rgba(255,255,255,0.25)",
  },

  itemText: {
    color: "white",
    fontSize: 20,
  },

  gameButton: {
    marginTop: 20,
    marginRight: 20,
    padding: 15,
    backgroundColor: "rgba(0,0,0,0.25)",
    borderRadius: 12,
  },

  gameButtonText: {
    color: "white",
    fontSize: 16,
  },

  bottomBar: {
    position: "absolute",
    bottom: 25,
    left: 20,
    right: 20,
  },

  gameLabel: {
    color: "white",
    fontSize: 12,
    opacity: 0.7,
  },

  gameName: {
    color: "white",
    fontSize: 18,
    marginTop: 5,
  },

  footerText: {
    color: "white",
    opacity: 0.6,
    fontSize: 12,
    marginTop: 10,
  },
});
