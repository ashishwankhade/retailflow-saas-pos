package com.retailflow.payload.StoreAnalysis;

import com.retailflow.payload.dto.BranchDTO;
import com.retailflow.payload.dto.ProductDTO;
import com.retailflow.payload.dto.RefundDTO;
import com.retailflow.payload.dto.UserDTO;
import lombok.Builder;
import lombok.Data;

import java.util.List;

@Data
@Builder
public class StoreAlertDTO {
    private List<ProductDTO> lowStockAlerts;
    private List<BranchDTO> noSalesToday;
    private List<RefundDTO> refundSpikeAlerts;
    private List<UserDTO> inactiveCashiers;
}

