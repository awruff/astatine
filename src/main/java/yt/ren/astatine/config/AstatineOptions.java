package yt.ren.astatine.config;

public final class AstatineOptions {
	private static final AstatineConfig CONFIG = AstatineConfig.INSTANCE;

	public static final int MAX_CHUNK_THREADS = Math.max(1, Runtime.getRuntime().availableProcessors());

	public static final ConfigOption.Int CHUNK_UPDATE_THREADS = CONFIG.integer("performance.chunkUpdateThreads", 0, 0, MAX_CHUNK_THREADS);


	static {
		CONFIG.load();
	}

	private AstatineOptions() {
	}

	/**
	 * Loads the config if it hasn't been loaded yet.
	 */
	public static void init() {
	}

	public static int chunkUpdateThreads() {
		int configured = CHUNK_UPDATE_THREADS.getInt();
		return configured > 0 ? configured : Math.clamp(Runtime.getRuntime().availableProcessors() / 2, 1, 8);
	}
}
