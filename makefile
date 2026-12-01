JAVA = java
JAVAC = javac
SRC_DIR = src
OUT_DIR = bin
LIB_DIR = lib
RES_DIR = res

CLASSPATH = $(OUT_DIR):$(LIB_DIR)/*

SOURCES := ${shell find $(SRC_DIR) -name "*.java"}

clean:
	rm -rf $(OUT_DIR)

build: clean
	mkdir -p $(OUT_DIR)
	$(JAVAC) -cp "$(LIB_DIR)/*" -d $(OUT_DIR) $(SOURCES)
	cp -R $(RES_DIR)/* $(OUT_DIR)/

run: build
	$(JAVA) -cp "$(CLASSPATH)" com.duncan.whosthatpokemon.MainRunner