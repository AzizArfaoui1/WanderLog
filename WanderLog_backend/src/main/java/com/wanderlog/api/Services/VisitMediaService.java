package com.wanderlog.api.Services;

import com.wanderlog.api.Domain.VisitMedia;
import java.util.List;

public interface VisitMediaService {
    List<VisitMedia> retrieveAllVisitMedias();
    VisitMedia retrieveVisitMedia(Long id);
    VisitMedia addVisitMedia(VisitMedia visitMedia);
    void removeVisitMedia(Long id);
    VisitMedia modifyVisitMedia(VisitMedia visitMedia);
}
