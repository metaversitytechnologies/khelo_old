package com.exchange.api.service;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.exchange.api.bean.ExMatchOddsBet;
import com.exchange.api.bean.SelectionIds;
import com.exchange.api.bean.UserLiability;
import com.exchange.api.repositiry.LiabilityRepository;

@Service
public class BetDeleteService {

	public UserLiability validateUserLibilityForFancy(List<ExMatchOddsBet> betList, int betIdToDelete) {

		UserLiability userLibility = liabilityRepository.findByUseridAndMatchidAndMarketidAndIsactive(betList.get(0).getUserid(), betList.get(0).getMatchid(),
				betList.get(0).getMarketid(), true);
		if (null == userLibility) {
			return null;

		}

		Map<Integer, Double> libilityList = new HashMap<Integer, Double>();
		double pnl1 = 0, pnl2 = 0;
		if (betList.get(0).getMarketname().equals("Fancy2Market")
				|| betList.get(0).getMarketname().toUpperCase().equals("FANCY")) {

			List<Integer> oddsList = new ArrayList<Integer>();
			for (ExMatchOddsBet bet : betList) {
				if (!oddsList.contains(bet.getOdds().intValue())) oddsList.add(bet.getOdds().intValue());
			}

			int min = Collections.min(oddsList);
			if (min > 0) min--;
			for (int i = min; i <= Collections.max(oddsList) + 1; i++) {
				libilityList.put(i, 0d);
			}

			for (ExMatchOddsBet bet : betList) {
				if (betIdToDelete == bet.getId()) continue;
				if (bet.getIsback()) {
					for (int i : libilityList.keySet()) {
						if (i >= bet.getOdds()) {
							libilityList.put(i, libilityList.get(i) +
									((bet.getStake() * bet.getPricevalue())
											/ 100.0d));
						} else {
							libilityList.put(i, libilityList.get(i) -
									bet.getStake());
						}
					}
				} else {
					for (int i : libilityList.keySet()) {
						if (i < bet.getOdds()) {
							libilityList.put(i, libilityList.get(i) +
									bet.getStake());
						} else {
							libilityList.put(i, libilityList.get(i) -
									((bet.getStake() * bet.getPricevalue())
											/ 100.0d));
						}
					}

				}
			}
			pnl1 = Collections.min(libilityList.values());
		} else {
			for (ExMatchOddsBet bet : betList) {
				if (betIdToDelete == bet.getId()) continue;
				if (bet.getIsback()) {
					pnl1 += bet.getStake() * bet.getOdds()
							- bet.getStake();
					pnl2 += -bet.getStake();
				} else {
					pnl1 += -(bet.getStake() * bet.getOdds()
							- bet.getStake());
					pnl2 += bet.getStake();
				}
			}
		}

		double tempLibility = (pnl1 < pnl2) ? pnl1 : pnl2;
		tempLibility = (tempLibility > 0) ? 0: -1 * tempLibility;

		userLibility.setIsmongodbupdated(false);
		userLibility.setPnl1(pnl1);
		userLibility.setPnl2(pnl2);

		userLibility.setLiability(pnl1 < pnl2? pnl1 : pnl2);
		userLibility.setLiability(userLibility.getLiability() < 0 ? Math.abs(userLibility.getLiability()) : 0);
		userLibility.setPnl3(pnl1 > pnl2? pnl1 : pnl2);
		userLibility.setPnl3(userLibility.getPnl3() > 0 ? Math.abs(userLibility.getPnl3()) : 0);


		return userLibility;

	}
	
	
	public UserLiability validateUserLibility(List<SelectionIds> selectionid, List<ExMatchOddsBet> betList, int deleteBetId) {
		String marketName = betList.get(0).getMarketname();
		UserLiability userLibility = liabilityRepository.findByUseridAndMatchidAndMarketidAndIsactive(betList.get(0).getUserid(), betList.get(0).getMatchid(), betList.get(0).getMarketid(), true);

		if (null == userLibility) {
			return null;
		}


		double pnl1 = 0, pnl2 = 0, pnl3 = 0;

		if ("Match Odds".equals(marketName) ||
				"Tied Match".equals(marketName) || 
				"Completed Match".equals(marketName)) {
			for (ExMatchOddsBet bet : betList) {
				if (deleteBetId == bet.getId()) continue;
				if (bet.getIsback()) {
					if (selectionid.get(0).getSelectionid() == bet.getSelectionid()) {
						pnl1 += bet.getStake() * bet.getOdds()
								- bet.getStake();
						pnl2 += -bet.getStake();
						if (selectionid.size() > 2)
							pnl3 += -bet.getStake();
					} else if (selectionid.get(1).getSelectionid() == bet.getSelectionid()) {
						pnl1 += -bet.getStake();
						pnl2 += bet.getStake() * bet.getOdds()
								- bet.getStake();
						if (selectionid.size() > 2)
							pnl3 += -bet.getStake();

					} else if (selectionid.get(2).getSelectionid() == bet.getSelectionid()) {
						pnl1 += -bet.getStake();
						pnl2 += -bet.getStake();
						pnl3 += bet.getStake() * bet.getOdds()
								- bet.getStake();
					}
				} else {
					if (selectionid.get(0).getSelectionid() == bet.getSelectionid()) {
						pnl1 += -(bet.getStake() * bet.getOdds()
								- bet.getStake());
						pnl2 += bet.getStake();
						if (selectionid.size() > 2)
							pnl3 += bet.getStake();
					} else if (selectionid.get(1).getSelectionid() == bet.getSelectionid()) {
						pnl1 += bet.getStake();
						pnl2 += -(bet.getStake() * bet.getOdds()
								- bet.getStake());
						if (selectionid.size() > 2)
							pnl3 += bet.getStake();

					} else if (selectionid.get(2).getSelectionid() == bet.getSelectionid()) {
						pnl1 += bet.getStake();
						pnl2 += bet.getStake();
						pnl3 += -(bet.getStake() * bet.getOdds()
								- bet.getStake());
					}
				}
			}

		} else if ("Bookmaker".equals(marketName) || "Bookmaker 0%Comm".equals(marketName)
				|| "TOSS".equals(marketName.toUpperCase())
				|| marketName.toUpperCase().contains("BOOKMAKER")) {
			for (ExMatchOddsBet bet : betList) {
				if (deleteBetId == bet.getId()) continue;
				if (bet.getIsback()) {
					if (selectionid.get(0).getSelectionid() == bet.getSelectionid()) {
						pnl1 += bet.getStake() * bet.getOdds();
						pnl2 += -bet.getStake();
						if (selectionid.size() > 2)
							pnl3 += -bet.getStake();
					} else if (selectionid.get(1).getSelectionid() == bet.getSelectionid()) {
						pnl1 += -bet.getStake();
						pnl2 += bet.getStake() * bet.getOdds();
						if (selectionid.size() > 2)
							pnl3 += -bet.getStake();

					} else if (selectionid.get(2).getSelectionid() == bet.getSelectionid()) {
						pnl1 += -bet.getStake();
						pnl2 += -bet.getStake();
						pnl3 += bet.getStake() * bet.getOdds();
					}
				} else {
					if (selectionid.get(0).getSelectionid() == bet.getSelectionid()) {
						pnl1 += -(bet.getStake() * bet.getOdds());
						pnl2 += bet.getStake();
						if (selectionid.size() > 2)
							pnl3 += bet.getStake();
					} else if (selectionid.get(1).getSelectionid() == bet.getSelectionid()) {
						pnl1 += bet.getStake();
						pnl2 += -(bet.getStake() * bet.getOdds());
						if (selectionid.size() > 2)
							pnl3 += bet.getStake();

					} else if (selectionid.get(2).getSelectionid() == bet.getSelectionid()) {
						pnl1 += bet.getStake();
						pnl2 += bet.getStake();
						pnl3 += -(bet.getStake() * bet.getOdds());
					}
				}
			}
		} else {
			for (ExMatchOddsBet bet : betList) {
				if (deleteBetId == bet.getId()) continue;
				if (bet.getIsback()) {
					if (selectionid.get(0).getSelectionid() == bet.getSelectionid()) {
						pnl1 += bet.getStake() * bet.getOdds()
								- bet.getStake();
						pnl2 += -bet.getStake();
						if (selectionid.size() > 2)
							pnl3 += -bet.getStake();
					} else if (selectionid.get(1).getSelectionid() == bet.getSelectionid()) {
						pnl1 += -bet.getStake();
						pnl2 += bet.getStake() * bet.getOdds()
								- bet.getStake();
						if (selectionid.size() > 2)
							pnl3 += -bet.getStake();

					} else if (selectionid.get(2).getSelectionid() == bet.getSelectionid()) {
						pnl1 += -bet.getStake();
						pnl2 += -bet.getStake();
						pnl3 += bet.getStake() * bet.getOdds()
								- bet.getStake();
					}
				} else {
					if (selectionid.get(0).getSelectionid() == bet.getSelectionid()) {
						pnl1 += -(bet.getStake() * bet.getOdds()
								- bet.getStake());
						pnl2 += bet.getStake();
						if (selectionid.size() > 2)
							pnl3 += bet.getStake();
					} else if (selectionid.get(1).getSelectionid() == bet.getSelectionid()) {
						pnl1 += bet.getStake();
						pnl2 += -(bet.getStake() * bet.getOdds()
								- bet.getStake());
						if (selectionid.size() > 2)
							pnl3 += bet.getStake();

					} else if (selectionid.get(2).getSelectionid() == bet.getSelectionid()) {
						pnl1 += bet.getStake();
						pnl2 += bet.getStake();
						pnl3 += -(bet.getStake() * bet.getOdds()
								- bet.getStake());
					}
				}
			}

		}


		double tempLibility = (pnl1 < pnl2) ? ((pnl1 < pnl3) ? pnl1 : pnl3) : ((pnl2 < pnl3) ? pnl2 : pnl3);
		tempLibility = (tempLibility > 0) ? 0: -1 * tempLibility;



		userLibility.setIsmongodbupdated(false);
		userLibility.setPnl1(pnl1);
		userLibility.setPnl2(pnl2);
		userLibility.setPnl3(pnl3);
		userLibility.setLiability(pnl1 < pnl2?(pnl1 < pnl3 ? pnl1 : pnl3):(pnl2 < pnl3 ? pnl2: pnl3));
		userLibility.setLiability(userLibility.getLiability() < 0 ? Math.abs(userLibility.getLiability()) : 0);

		return userLibility;
	}
	
	@Autowired
	LiabilityRepository liabilityRepository;
}
