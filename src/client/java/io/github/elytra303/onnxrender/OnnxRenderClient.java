package io.github.elytra303.onnxrender;

import net.fabricmc.api.ClientModInitializer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class OnnxRenderClient implements ClientModInitializer {
    private static final Logger LOGGER = LoggerFactory.getLogger("onnx-render");

    @Override
    public void onInitializeClient() {
        LOGGER.info("onnx render initialized");
    }
}
