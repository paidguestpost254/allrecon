import com.allrecon.utils.AllReconLog;
package com.allrecon.app.hydra.install;

import com.allrecon.app.R;

public enum HydraInstallStage {
    REFRESH(R.string.hydra_install_stage_refresh),
    INSTALL(R.string.hydra_install_stage_install),
    VERIFY(R.string.hydra_install_stage_verify);

    public final int titleRes;

    HydraInstallStage(int titleRes) {
        this.titleRes = titleRes;
    }
}
