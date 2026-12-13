/*
 * This file is part of sdlink-core, licensed under the MIT License (MIT).
 * Copyright HypherionSA and Contributors
 */
package com.hypherionmc.sdlink.core.config.impl;

import com.hypherionmc.sdlink.core.config.SDLinkConfig;
import com.hypherionmc.craterlib.libs.moonconfig.core.conversion.Path;
import com.hypherionmc.craterlib.libs.moonconfig.core.conversion.SpecComment;

/**
 * @author HypherionSA
 * General Mod Settings config Structure
 */
public final class GeneralConfigSettings {

    @Path("enabled")
    @SpecComment("Should the mod be enabled or not")
    public boolean enabled = true;

    @Path("debugging")
    @SpecComment("Enable Additional Logging. Used for Fault Finding. WARNING: CAUSES LOG SPAM!")
    public boolean debugging = false;

    @Path("language")
    @SpecComment("The active language to use for built in messages. Defaults to en_us if a language is not found")
    public String language = "en_us";

    @Path("largeServer")
    @SpecComment("Encrypt the access control databases. Required for bots going through verification")
    public boolean largeServer = false;

    @Path("dontLogMessages")
    @SpecComment("Stop discord chat messages from showing up in the logs. Optional requirement for bots going through verification")
    public boolean dontLogMessages = false;

    @Path("configVersion")
    @SpecComment("Internal version control. DO NOT TOUCH!")
    public int configVersion = SDLinkConfig.configVer;
}
