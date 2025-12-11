package org.example.utils.config;

public enum ConfigData {

    BASE_URL {
        public String getValue() {
            return ConfigReader.getConfigProperty("automation.url");
        }
    };

    public abstract String getValue();

    @Override
    public String toString() {
        return this.getValue();
    }
}
