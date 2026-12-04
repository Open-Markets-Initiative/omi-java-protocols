package omi.koscom.mdcsrealtime.securitiesa.exture.v2_020.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.koscom.mdcsrealtime.securitiesa.exture.v2_020.fields.ADesignatedNumberForAnIssueField;
import omi.koscom.mdcsrealtime.securitiesa.exture.v2_020.fields.ArbitrageAskPrincipalTradingValueField;
import omi.koscom.mdcsrealtime.securitiesa.exture.v2_020.fields.ArbitrageAskPrincipalTradingVolumeField;
import omi.koscom.mdcsrealtime.securitiesa.exture.v2_020.fields.ArbitrageAskTrustTradingValueField;
import omi.koscom.mdcsrealtime.securitiesa.exture.v2_020.fields.ArbitrageAskTrustTradingVolumeField;
import omi.koscom.mdcsrealtime.securitiesa.exture.v2_020.fields.ArbitrageBidPrincipalTradingValueField;
import omi.koscom.mdcsrealtime.securitiesa.exture.v2_020.fields.ArbitrageBidPrincipalTradingVolumeField;
import omi.koscom.mdcsrealtime.securitiesa.exture.v2_020.fields.ArbitrageBidTrustTradingValueField;
import omi.koscom.mdcsrealtime.securitiesa.exture.v2_020.fields.ArbitrageBidTrustTradingVolumeField;
import omi.koscom.mdcsrealtime.securitiesa.exture.v2_020.fields.BuySideArbitrageQuantityField;
import omi.koscom.mdcsrealtime.securitiesa.exture.v2_020.fields.BuySideArbitrageTradingRemainingQuantityField;
import omi.koscom.mdcsrealtime.securitiesa.exture.v2_020.fields.BuySideNonArbitrageQuantityField;
import omi.koscom.mdcsrealtime.securitiesa.exture.v2_020.fields.BuySideNonArbitrageRemainingQuantityField;
import omi.koscom.mdcsrealtime.securitiesa.exture.v2_020.fields.EndKeywordField;
import omi.koscom.mdcsrealtime.securitiesa.exture.v2_020.fields.IsinCodeField;
import omi.koscom.mdcsrealtime.securitiesa.exture.v2_020.fields.NonArbitrageAskPrincipalTradingValueField;
import omi.koscom.mdcsrealtime.securitiesa.exture.v2_020.fields.NonArbitrageAskPrincipalTradingVolumeField;
import omi.koscom.mdcsrealtime.securitiesa.exture.v2_020.fields.NonArbitrageAskTrustTradingValueField;
import omi.koscom.mdcsrealtime.securitiesa.exture.v2_020.fields.NonArbitrageAskTrustTradingVolumeField;
import omi.koscom.mdcsrealtime.securitiesa.exture.v2_020.fields.NonArbitrageBidPrincipalTradingValueField;
import omi.koscom.mdcsrealtime.securitiesa.exture.v2_020.fields.NonArbitrageBidPrincipalTradingVolumeField;
import omi.koscom.mdcsrealtime.securitiesa.exture.v2_020.fields.NonArbitrageBidTrustTradingValueField;
import omi.koscom.mdcsrealtime.securitiesa.exture.v2_020.fields.NonArbitrageBidTrustTradingVolumeField;
import omi.koscom.mdcsrealtime.securitiesa.exture.v2_020.fields.SellSideArbitrageQuantityField;
import omi.koscom.mdcsrealtime.securitiesa.exture.v2_020.fields.SellSideArbitrageTradingRemainingQuantityField;
import omi.koscom.mdcsrealtime.securitiesa.exture.v2_020.fields.SellSideNonArbitrageQuantityField;
import omi.koscom.mdcsrealtime.securitiesa.exture.v2_020.fields.SellSideNonArbitrageRemainingQuantityField;
import omi.koscom.mdcsrealtime.securitiesa.exture.v2_020.types.Field;
import omi.koscom.mdcsrealtime.securitiesa.exture.v2_020.types.Message;
import omi.koscom.mdcsrealtime.securitiesa.exture.v2_020.types.PrintOptions;

/**
 * Represents the SecuritiesProgramTradingInformationPerIssueAggregatedMessage message from the SecuritiesA protocol.
 *
 * <p>Program Trading Information per Issue Aggregated Information (IFMSSTD0009). Per-issue arbitrage / non-arbitrage remaining and traded quantities, plus ask/bid trust and principal trading volumes and values.</p>
 */
public final class SecuritiesProgramTradingInformationPerIssueAggregatedMessage implements Message {

    /**
     * This message's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 395;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Securities Program Trading Information Per Issue Aggregated Message";

    /**
     * ISIN Code.
     */
    private final IsinCodeField isinCode = new IsinCodeField();

    /**
     * A designated number for each issue on a daily basis - Market(Information Product) : KOSPI(Securities A, Securities C), KOSDAQ(Securities B), KONEX(Securities B), Derivatives(DRV A), Spot Gold(Commodit.
     */
    private final ADesignatedNumberForAnIssueField aDesignatedNumberForAnIssue = new ADesignatedNumberForAnIssueField();

    /**
     * Sell-side Arbitrage Trading Remaining Quantity.
     */
    private final SellSideArbitrageTradingRemainingQuantityField sellSideArbitrageTradingRemainingQuantity = new SellSideArbitrageTradingRemainingQuantityField();

    /**
     * Buy-side Arbitrage Trading Remaining Quantity.
     */
    private final BuySideArbitrageTradingRemainingQuantityField buySideArbitrageTradingRemainingQuantity = new BuySideArbitrageTradingRemainingQuantityField();

    /**
     * Sell-side Non-arbitrage Remaining Quantity.
     */
    private final SellSideNonArbitrageRemainingQuantityField sellSideNonArbitrageRemainingQuantity = new SellSideNonArbitrageRemainingQuantityField();

    /**
     * Buy-side Non-arbitrage Remaining Quantity.
     */
    private final BuySideNonArbitrageRemainingQuantityField buySideNonArbitrageRemainingQuantity = new BuySideNonArbitrageRemainingQuantityField();

    /**
     * Sell-side Arbitrage Quantity.
     */
    private final SellSideArbitrageQuantityField sellSideArbitrageQuantity = new SellSideArbitrageQuantityField();

    /**
     * Buy-side Arbitrage Quantity.
     */
    private final BuySideArbitrageQuantityField buySideArbitrageQuantity = new BuySideArbitrageQuantityField();

    /**
     * Sell-side Non-arbitrage Quantity.
     */
    private final SellSideNonArbitrageQuantityField sellSideNonArbitrageQuantity = new SellSideNonArbitrageQuantityField();

    /**
     * Buy-side Non-arbitrage Quantity.
     */
    private final BuySideNonArbitrageQuantityField buySideNonArbitrageQuantity = new BuySideNonArbitrageQuantityField();

    /**
     * Arbitrage Ask Trust Trading Volume.
     */
    private final ArbitrageAskTrustTradingVolumeField arbitrageAskTrustTradingVolume = new ArbitrageAskTrustTradingVolumeField();

    /**
     * Arbitrage Ask Principal Trading Volume.
     */
    private final ArbitrageAskPrincipalTradingVolumeField arbitrageAskPrincipalTradingVolume = new ArbitrageAskPrincipalTradingVolumeField();

    /**
     * Arbitrage Bid Trust Trading Volume.
     */
    private final ArbitrageBidTrustTradingVolumeField arbitrageBidTrustTradingVolume = new ArbitrageBidTrustTradingVolumeField();

    /**
     * Arbitrage Bid Principal Trading Volume.
     */
    private final ArbitrageBidPrincipalTradingVolumeField arbitrageBidPrincipalTradingVolume = new ArbitrageBidPrincipalTradingVolumeField();

    /**
     * Non-Arbitrage Ask Trust Trading Volume.
     */
    private final NonArbitrageAskTrustTradingVolumeField nonArbitrageAskTrustTradingVolume = new NonArbitrageAskTrustTradingVolumeField();

    /**
     * Non-Arbitrage Ask Principal Trading Volume.
     */
    private final NonArbitrageAskPrincipalTradingVolumeField nonArbitrageAskPrincipalTradingVolume = new NonArbitrageAskPrincipalTradingVolumeField();

    /**
     * Non-Arbitrage Bid Trust Trading Volume.
     */
    private final NonArbitrageBidTrustTradingVolumeField nonArbitrageBidTrustTradingVolume = new NonArbitrageBidTrustTradingVolumeField();

    /**
     * Non-Arbitrage Bid Principal Trading Volume.
     */
    private final NonArbitrageBidPrincipalTradingVolumeField nonArbitrageBidPrincipalTradingVolume = new NonArbitrageBidPrincipalTradingVolumeField();

    /**
     * Arbitrage Ask Trust Trading Value.
     */
    private final ArbitrageAskTrustTradingValueField arbitrageAskTrustTradingValue = new ArbitrageAskTrustTradingValueField();

    /**
     * Arbitrage Ask Principal Trading Value.
     */
    private final ArbitrageAskPrincipalTradingValueField arbitrageAskPrincipalTradingValue = new ArbitrageAskPrincipalTradingValueField();

    /**
     * Arbitrage Bid Trust Trading Value.
     */
    private final ArbitrageBidTrustTradingValueField arbitrageBidTrustTradingValue = new ArbitrageBidTrustTradingValueField();

    /**
     * Arbitrage Bid Principal Trading Value.
     */
    private final ArbitrageBidPrincipalTradingValueField arbitrageBidPrincipalTradingValue = new ArbitrageBidPrincipalTradingValueField();

    /**
     * Non-Arbitrage Ask Trust Trading Value.
     */
    private final NonArbitrageAskTrustTradingValueField nonArbitrageAskTrustTradingValue = new NonArbitrageAskTrustTradingValueField();

    /**
     * Non-Arbitrage Ask Principal Trading Value.
     */
    private final NonArbitrageAskPrincipalTradingValueField nonArbitrageAskPrincipalTradingValue = new NonArbitrageAskPrincipalTradingValueField();

    /**
     * Non-Arbitrage Bid Trust Trading Value.
     */
    private final NonArbitrageBidTrustTradingValueField nonArbitrageBidTrustTradingValue = new NonArbitrageBidTrustTradingValueField();

    /**
     * Non-Arbitrage Bid Principal Trading Value.
     */
    private final NonArbitrageBidPrincipalTradingValueField nonArbitrageBidPrincipalTradingValue = new NonArbitrageBidPrincipalTradingValueField();

    /**
     * End of text sentinel (0xFF).
     */
    private final EndKeywordField endKeyword = new EndKeywordField();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = List.of(isinCode, aDesignatedNumberForAnIssue, sellSideArbitrageTradingRemainingQuantity, buySideArbitrageTradingRemainingQuantity, sellSideNonArbitrageRemainingQuantity, buySideNonArbitrageRemainingQuantity, sellSideArbitrageQuantity, buySideArbitrageQuantity, sellSideNonArbitrageQuantity, buySideNonArbitrageQuantity, arbitrageAskTrustTradingVolume, arbitrageAskPrincipalTradingVolume, arbitrageBidTrustTradingVolume, arbitrageBidPrincipalTradingVolume, nonArbitrageAskTrustTradingVolume, nonArbitrageAskPrincipalTradingVolume, nonArbitrageBidTrustTradingVolume, nonArbitrageBidPrincipalTradingVolume, arbitrageAskTrustTradingValue, arbitrageAskPrincipalTradingValue, arbitrageBidTrustTradingValue, arbitrageBidPrincipalTradingValue, nonArbitrageAskTrustTradingValue, nonArbitrageAskPrincipalTradingValue, nonArbitrageBidTrustTradingValue, nonArbitrageBidPrincipalTradingValue, endKeyword);

    private byte[] buffer;

    private boolean decoded;

    /**
     * ISIN Code.
     *
     * @return the IsinCode field
     */
    public IsinCodeField isinCode() {
        return isinCode;
    }

    /**
     * A designated number for each issue on a daily basis - Market(Information Product) : KOSPI(Securities A, Securities C), KOSDAQ(Securities B), KONEX(Securities B), Derivatives(DRV A), Spot Gold(Commodit.
     *
     * @return the ADesignatedNumberForAnIssue field
     */
    public ADesignatedNumberForAnIssueField aDesignatedNumberForAnIssue() {
        return aDesignatedNumberForAnIssue;
    }

    /**
     * Sell-side Arbitrage Trading Remaining Quantity.
     *
     * @return the SellSideArbitrageTradingRemainingQuantity field
     */
    public SellSideArbitrageTradingRemainingQuantityField sellSideArbitrageTradingRemainingQuantity() {
        return sellSideArbitrageTradingRemainingQuantity;
    }

    /**
     * Buy-side Arbitrage Trading Remaining Quantity.
     *
     * @return the BuySideArbitrageTradingRemainingQuantity field
     */
    public BuySideArbitrageTradingRemainingQuantityField buySideArbitrageTradingRemainingQuantity() {
        return buySideArbitrageTradingRemainingQuantity;
    }

    /**
     * Sell-side Non-arbitrage Remaining Quantity.
     *
     * @return the SellSideNonArbitrageRemainingQuantity field
     */
    public SellSideNonArbitrageRemainingQuantityField sellSideNonArbitrageRemainingQuantity() {
        return sellSideNonArbitrageRemainingQuantity;
    }

    /**
     * Buy-side Non-arbitrage Remaining Quantity.
     *
     * @return the BuySideNonArbitrageRemainingQuantity field
     */
    public BuySideNonArbitrageRemainingQuantityField buySideNonArbitrageRemainingQuantity() {
        return buySideNonArbitrageRemainingQuantity;
    }

    /**
     * Sell-side Arbitrage Quantity.
     *
     * @return the SellSideArbitrageQuantity field
     */
    public SellSideArbitrageQuantityField sellSideArbitrageQuantity() {
        return sellSideArbitrageQuantity;
    }

    /**
     * Buy-side Arbitrage Quantity.
     *
     * @return the BuySideArbitrageQuantity field
     */
    public BuySideArbitrageQuantityField buySideArbitrageQuantity() {
        return buySideArbitrageQuantity;
    }

    /**
     * Sell-side Non-arbitrage Quantity.
     *
     * @return the SellSideNonArbitrageQuantity field
     */
    public SellSideNonArbitrageQuantityField sellSideNonArbitrageQuantity() {
        return sellSideNonArbitrageQuantity;
    }

    /**
     * Buy-side Non-arbitrage Quantity.
     *
     * @return the BuySideNonArbitrageQuantity field
     */
    public BuySideNonArbitrageQuantityField buySideNonArbitrageQuantity() {
        return buySideNonArbitrageQuantity;
    }

    /**
     * Arbitrage Ask Trust Trading Volume.
     *
     * @return the ArbitrageAskTrustTradingVolume field
     */
    public ArbitrageAskTrustTradingVolumeField arbitrageAskTrustTradingVolume() {
        return arbitrageAskTrustTradingVolume;
    }

    /**
     * Arbitrage Ask Principal Trading Volume.
     *
     * @return the ArbitrageAskPrincipalTradingVolume field
     */
    public ArbitrageAskPrincipalTradingVolumeField arbitrageAskPrincipalTradingVolume() {
        return arbitrageAskPrincipalTradingVolume;
    }

    /**
     * Arbitrage Bid Trust Trading Volume.
     *
     * @return the ArbitrageBidTrustTradingVolume field
     */
    public ArbitrageBidTrustTradingVolumeField arbitrageBidTrustTradingVolume() {
        return arbitrageBidTrustTradingVolume;
    }

    /**
     * Arbitrage Bid Principal Trading Volume.
     *
     * @return the ArbitrageBidPrincipalTradingVolume field
     */
    public ArbitrageBidPrincipalTradingVolumeField arbitrageBidPrincipalTradingVolume() {
        return arbitrageBidPrincipalTradingVolume;
    }

    /**
     * Non-Arbitrage Ask Trust Trading Volume.
     *
     * @return the NonArbitrageAskTrustTradingVolume field
     */
    public NonArbitrageAskTrustTradingVolumeField nonArbitrageAskTrustTradingVolume() {
        return nonArbitrageAskTrustTradingVolume;
    }

    /**
     * Non-Arbitrage Ask Principal Trading Volume.
     *
     * @return the NonArbitrageAskPrincipalTradingVolume field
     */
    public NonArbitrageAskPrincipalTradingVolumeField nonArbitrageAskPrincipalTradingVolume() {
        return nonArbitrageAskPrincipalTradingVolume;
    }

    /**
     * Non-Arbitrage Bid Trust Trading Volume.
     *
     * @return the NonArbitrageBidTrustTradingVolume field
     */
    public NonArbitrageBidTrustTradingVolumeField nonArbitrageBidTrustTradingVolume() {
        return nonArbitrageBidTrustTradingVolume;
    }

    /**
     * Non-Arbitrage Bid Principal Trading Volume.
     *
     * @return the NonArbitrageBidPrincipalTradingVolume field
     */
    public NonArbitrageBidPrincipalTradingVolumeField nonArbitrageBidPrincipalTradingVolume() {
        return nonArbitrageBidPrincipalTradingVolume;
    }

    /**
     * Arbitrage Ask Trust Trading Value.
     *
     * @return the ArbitrageAskTrustTradingValue field
     */
    public ArbitrageAskTrustTradingValueField arbitrageAskTrustTradingValue() {
        return arbitrageAskTrustTradingValue;
    }

    /**
     * Arbitrage Ask Principal Trading Value.
     *
     * @return the ArbitrageAskPrincipalTradingValue field
     */
    public ArbitrageAskPrincipalTradingValueField arbitrageAskPrincipalTradingValue() {
        return arbitrageAskPrincipalTradingValue;
    }

    /**
     * Arbitrage Bid Trust Trading Value.
     *
     * @return the ArbitrageBidTrustTradingValue field
     */
    public ArbitrageBidTrustTradingValueField arbitrageBidTrustTradingValue() {
        return arbitrageBidTrustTradingValue;
    }

    /**
     * Arbitrage Bid Principal Trading Value.
     *
     * @return the ArbitrageBidPrincipalTradingValue field
     */
    public ArbitrageBidPrincipalTradingValueField arbitrageBidPrincipalTradingValue() {
        return arbitrageBidPrincipalTradingValue;
    }

    /**
     * Non-Arbitrage Ask Trust Trading Value.
     *
     * @return the NonArbitrageAskTrustTradingValue field
     */
    public NonArbitrageAskTrustTradingValueField nonArbitrageAskTrustTradingValue() {
        return nonArbitrageAskTrustTradingValue;
    }

    /**
     * Non-Arbitrage Ask Principal Trading Value.
     *
     * @return the NonArbitrageAskPrincipalTradingValue field
     */
    public NonArbitrageAskPrincipalTradingValueField nonArbitrageAskPrincipalTradingValue() {
        return nonArbitrageAskPrincipalTradingValue;
    }

    /**
     * Non-Arbitrage Bid Trust Trading Value.
     *
     * @return the NonArbitrageBidTrustTradingValue field
     */
    public NonArbitrageBidTrustTradingValueField nonArbitrageBidTrustTradingValue() {
        return nonArbitrageBidTrustTradingValue;
    }

    /**
     * Non-Arbitrage Bid Principal Trading Value.
     *
     * @return the NonArbitrageBidPrincipalTradingValue field
     */
    public NonArbitrageBidPrincipalTradingValueField nonArbitrageBidPrincipalTradingValue() {
        return nonArbitrageBidPrincipalTradingValue;
    }

    /**
     * End of text sentinel (0xFF).
     *
     * @return the EndKeyword field
     */
    public EndKeywordField endKeyword() {
        return endKeyword;
    }

    @Override
    public Optional<Character> type() {
        return Optional.empty();
    }

    @Override
    public int byteLength() {
        return BYTE_LENGTH;
    }

    /**
     * Returns this message's declared padding runs, as consecutive offset and length pairs relative to the start of the message.
     *
     * <p>Padding carries no value: decode advances over it, and encode writes back what decode received, or zero for a message assembled from values. Use this to check a received message's padding where the specification constrains it, or to render a byte map of the layout.</p>
     *
     * @return the padding runs, empty when the layout has none
     */
    public static int[] padding() {
        return new int[0];
    }

    @Override
    public Optional<Instant> timestamp() {
        return Optional.empty();
    }

    @Override
    public boolean parseFrom(byte[] data, int offset) {
        return parseFrom(data, offset, data.length);
    }

    @Override
    public boolean parseFrom(byte[] data, int offset, int end) {
        clear();
        this.decoded = read(data, offset, end);

        int stop = Math.max(0, Math.min(data.length, offset + BYTE_LENGTH));
        this.buffer = Arrays.copyOfRange(data, Math.min(Math.max(offset, 0), stop), stop);
        return decoded;
    }

    private boolean read(byte[] data, int offset, int end) {
        if (offset < 0 || end > data.length || end - offset < BYTE_LENGTH) {
            return false;
        }

        int cursor = offset;
        if (!isinCode.parse(data, cursor)) {
            return false;
        }
        cursor += IsinCodeField.BYTE_LENGTH;
        if (!aDesignatedNumberForAnIssue.parse(data, cursor)) {
            return false;
        }
        cursor += ADesignatedNumberForAnIssueField.BYTE_LENGTH;
        if (!sellSideArbitrageTradingRemainingQuantity.parse(data, cursor)) {
            return false;
        }
        cursor += SellSideArbitrageTradingRemainingQuantityField.BYTE_LENGTH;
        if (!buySideArbitrageTradingRemainingQuantity.parse(data, cursor)) {
            return false;
        }
        cursor += BuySideArbitrageTradingRemainingQuantityField.BYTE_LENGTH;
        if (!sellSideNonArbitrageRemainingQuantity.parse(data, cursor)) {
            return false;
        }
        cursor += SellSideNonArbitrageRemainingQuantityField.BYTE_LENGTH;
        if (!buySideNonArbitrageRemainingQuantity.parse(data, cursor)) {
            return false;
        }
        cursor += BuySideNonArbitrageRemainingQuantityField.BYTE_LENGTH;
        if (!sellSideArbitrageQuantity.parse(data, cursor)) {
            return false;
        }
        cursor += SellSideArbitrageQuantityField.BYTE_LENGTH;
        if (!buySideArbitrageQuantity.parse(data, cursor)) {
            return false;
        }
        cursor += BuySideArbitrageQuantityField.BYTE_LENGTH;
        if (!sellSideNonArbitrageQuantity.parse(data, cursor)) {
            return false;
        }
        cursor += SellSideNonArbitrageQuantityField.BYTE_LENGTH;
        if (!buySideNonArbitrageQuantity.parse(data, cursor)) {
            return false;
        }
        cursor += BuySideNonArbitrageQuantityField.BYTE_LENGTH;
        if (!arbitrageAskTrustTradingVolume.parse(data, cursor)) {
            return false;
        }
        cursor += ArbitrageAskTrustTradingVolumeField.BYTE_LENGTH;
        if (!arbitrageAskPrincipalTradingVolume.parse(data, cursor)) {
            return false;
        }
        cursor += ArbitrageAskPrincipalTradingVolumeField.BYTE_LENGTH;
        if (!arbitrageBidTrustTradingVolume.parse(data, cursor)) {
            return false;
        }
        cursor += ArbitrageBidTrustTradingVolumeField.BYTE_LENGTH;
        if (!arbitrageBidPrincipalTradingVolume.parse(data, cursor)) {
            return false;
        }
        cursor += ArbitrageBidPrincipalTradingVolumeField.BYTE_LENGTH;
        if (!nonArbitrageAskTrustTradingVolume.parse(data, cursor)) {
            return false;
        }
        cursor += NonArbitrageAskTrustTradingVolumeField.BYTE_LENGTH;
        if (!nonArbitrageAskPrincipalTradingVolume.parse(data, cursor)) {
            return false;
        }
        cursor += NonArbitrageAskPrincipalTradingVolumeField.BYTE_LENGTH;
        if (!nonArbitrageBidTrustTradingVolume.parse(data, cursor)) {
            return false;
        }
        cursor += NonArbitrageBidTrustTradingVolumeField.BYTE_LENGTH;
        if (!nonArbitrageBidPrincipalTradingVolume.parse(data, cursor)) {
            return false;
        }
        cursor += NonArbitrageBidPrincipalTradingVolumeField.BYTE_LENGTH;
        if (!arbitrageAskTrustTradingValue.parse(data, cursor)) {
            return false;
        }
        cursor += ArbitrageAskTrustTradingValueField.BYTE_LENGTH;
        if (!arbitrageAskPrincipalTradingValue.parse(data, cursor)) {
            return false;
        }
        cursor += ArbitrageAskPrincipalTradingValueField.BYTE_LENGTH;
        if (!arbitrageBidTrustTradingValue.parse(data, cursor)) {
            return false;
        }
        cursor += ArbitrageBidTrustTradingValueField.BYTE_LENGTH;
        if (!arbitrageBidPrincipalTradingValue.parse(data, cursor)) {
            return false;
        }
        cursor += ArbitrageBidPrincipalTradingValueField.BYTE_LENGTH;
        if (!nonArbitrageAskTrustTradingValue.parse(data, cursor)) {
            return false;
        }
        cursor += NonArbitrageAskTrustTradingValueField.BYTE_LENGTH;
        if (!nonArbitrageAskPrincipalTradingValue.parse(data, cursor)) {
            return false;
        }
        cursor += NonArbitrageAskPrincipalTradingValueField.BYTE_LENGTH;
        if (!nonArbitrageBidTrustTradingValue.parse(data, cursor)) {
            return false;
        }
        cursor += NonArbitrageBidTrustTradingValueField.BYTE_LENGTH;
        if (!nonArbitrageBidPrincipalTradingValue.parse(data, cursor)) {
            return false;
        }
        cursor += NonArbitrageBidPrincipalTradingValueField.BYTE_LENGTH;
        return endKeyword.parse(data, cursor);
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, BYTE_LENGTH, data.length);
        int cursor = offset;
        cursor = isinCode.encode(data, cursor);
        cursor = aDesignatedNumberForAnIssue.encode(data, cursor);
        cursor = sellSideArbitrageTradingRemainingQuantity.encode(data, cursor);
        cursor = buySideArbitrageTradingRemainingQuantity.encode(data, cursor);
        cursor = sellSideNonArbitrageRemainingQuantity.encode(data, cursor);
        cursor = buySideNonArbitrageRemainingQuantity.encode(data, cursor);
        cursor = sellSideArbitrageQuantity.encode(data, cursor);
        cursor = buySideArbitrageQuantity.encode(data, cursor);
        cursor = sellSideNonArbitrageQuantity.encode(data, cursor);
        cursor = buySideNonArbitrageQuantity.encode(data, cursor);
        cursor = arbitrageAskTrustTradingVolume.encode(data, cursor);
        cursor = arbitrageAskPrincipalTradingVolume.encode(data, cursor);
        cursor = arbitrageBidTrustTradingVolume.encode(data, cursor);
        cursor = arbitrageBidPrincipalTradingVolume.encode(data, cursor);
        cursor = nonArbitrageAskTrustTradingVolume.encode(data, cursor);
        cursor = nonArbitrageAskPrincipalTradingVolume.encode(data, cursor);
        cursor = nonArbitrageBidTrustTradingVolume.encode(data, cursor);
        cursor = nonArbitrageBidPrincipalTradingVolume.encode(data, cursor);
        cursor = arbitrageAskTrustTradingValue.encode(data, cursor);
        cursor = arbitrageAskPrincipalTradingValue.encode(data, cursor);
        cursor = arbitrageBidTrustTradingValue.encode(data, cursor);
        cursor = arbitrageBidPrincipalTradingValue.encode(data, cursor);
        cursor = nonArbitrageAskTrustTradingValue.encode(data, cursor);
        cursor = nonArbitrageAskPrincipalTradingValue.encode(data, cursor);
        cursor = nonArbitrageBidTrustTradingValue.encode(data, cursor);
        cursor = nonArbitrageBidPrincipalTradingValue.encode(data, cursor);
        cursor = endKeyword.encode(data, cursor);
        return cursor;
    }

    @Override
    public byte[] toBytes() {
        byte[] data = new byte[BYTE_LENGTH];
        encode(data, 0);
        return data;
    }

    @Override
    public void clear() {
        for (Field field : fields) {
            field.reset();
        }
        this.buffer = null;
        this.decoded = false;
    }

    @Override
    public boolean isDecoded() {
        return decoded;
    }

    @Override
    public boolean isRecognized() {
        for (Field field : fields) {
            if (!field.isRecognized()) {
                return false;
            }
        }
        return true;
    }

    @Override
    public boolean isValid() {
        for (Field field : fields) {
            if (!field.isValid()) {
                return false;
            }
        }
        return isRecognized();
    }

    /**
     * Returns a copy of the bytes this message was decoded from.
     *
     * <p>A failed decode leaves behind the partial range that was available, which is what a diagnostic needs to see.</p>
     *
     * @return the message bytes, or empty when no decode has been attempted
     */
    @Override
    public Optional<byte[]> raw() {
        if (buffer == null) {
            return Optional.empty();
        }
        return Optional.of(buffer.clone());
    }

    @Override
    public Optional<Field> failedAt() {
        if (buffer == null || decoded) {
            return Optional.empty();
        }
        for (Field field : fields) {
            if (!field.isDecoded()) {
                return Optional.of(field);
            }
        }
        return Optional.empty();
    }

    @Override
    public List<Field> fields() {
        return fields;
    }

    @Override
    public Optional<Field> field(String name) {
        return switch (name) {
            case "IsinCode" -> Optional.of(isinCode);
            case "ADesignatedNumberForAnIssue" -> Optional.of(aDesignatedNumberForAnIssue);
            case "SellSideArbitrageTradingRemainingQuantity" -> Optional.of(sellSideArbitrageTradingRemainingQuantity);
            case "BuySideArbitrageTradingRemainingQuantity" -> Optional.of(buySideArbitrageTradingRemainingQuantity);
            case "SellSideNonArbitrageRemainingQuantity" -> Optional.of(sellSideNonArbitrageRemainingQuantity);
            case "BuySideNonArbitrageRemainingQuantity" -> Optional.of(buySideNonArbitrageRemainingQuantity);
            case "SellSideArbitrageQuantity" -> Optional.of(sellSideArbitrageQuantity);
            case "BuySideArbitrageQuantity" -> Optional.of(buySideArbitrageQuantity);
            case "SellSideNonArbitrageQuantity" -> Optional.of(sellSideNonArbitrageQuantity);
            case "BuySideNonArbitrageQuantity" -> Optional.of(buySideNonArbitrageQuantity);
            case "ArbitrageAskTrustTradingVolume" -> Optional.of(arbitrageAskTrustTradingVolume);
            case "ArbitrageAskPrincipalTradingVolume" -> Optional.of(arbitrageAskPrincipalTradingVolume);
            case "ArbitrageBidTrustTradingVolume" -> Optional.of(arbitrageBidTrustTradingVolume);
            case "ArbitrageBidPrincipalTradingVolume" -> Optional.of(arbitrageBidPrincipalTradingVolume);
            case "NonArbitrageAskTrustTradingVolume" -> Optional.of(nonArbitrageAskTrustTradingVolume);
            case "NonArbitrageAskPrincipalTradingVolume" -> Optional.of(nonArbitrageAskPrincipalTradingVolume);
            case "NonArbitrageBidTrustTradingVolume" -> Optional.of(nonArbitrageBidTrustTradingVolume);
            case "NonArbitrageBidPrincipalTradingVolume" -> Optional.of(nonArbitrageBidPrincipalTradingVolume);
            case "ArbitrageAskTrustTradingValue" -> Optional.of(arbitrageAskTrustTradingValue);
            case "ArbitrageAskPrincipalTradingValue" -> Optional.of(arbitrageAskPrincipalTradingValue);
            case "ArbitrageBidTrustTradingValue" -> Optional.of(arbitrageBidTrustTradingValue);
            case "ArbitrageBidPrincipalTradingValue" -> Optional.of(arbitrageBidPrincipalTradingValue);
            case "NonArbitrageAskTrustTradingValue" -> Optional.of(nonArbitrageAskTrustTradingValue);
            case "NonArbitrageAskPrincipalTradingValue" -> Optional.of(nonArbitrageAskPrincipalTradingValue);
            case "NonArbitrageBidTrustTradingValue" -> Optional.of(nonArbitrageBidTrustTradingValue);
            case "NonArbitrageBidPrincipalTradingValue" -> Optional.of(nonArbitrageBidPrincipalTradingValue);
            case "EndKeyword" -> Optional.of(endKeyword);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof SecuritiesProgramTradingInformationPerIssueAggregatedMessage message)) {
            return List.of();
        }
        List<Field> changed = new ArrayList<>();
        for (int index = 0; index < fields.size(); index++) {
            if (!fields.get(index).equals(message.fields.get(index))) {
                changed.add(fields.get(index));
            }
        }
        return changed;
    }

    @Override
    public String toFormattedString(PrintOptions options) {
        StringBuilder builder = new StringBuilder();
        toFormattedString(builder, options);
        return builder.toString();
    }

    /**
     * Appends this message's formatted representation.
     *
     * <p>The identifier form renders the message name alone, which is what a debugger label or a log line tracking message flow needs. The compact form adds every field on the same line, and the default form indents one field per line.</p>
     *
     * @param builder the destination
     * @param options the display options
     */
    @Override
    public void toFormattedString(StringBuilder builder, PrintOptions options) {
        if (options.identifier()) {
            builder.append(NAME);
            return;
        }

        if (options.compact()) {
            builder.append(NAME).append(" { ");
            for (int index = 0; index < fields.size(); index++) {
                if (index > 0) {
                    builder.append(", ");
                }
                fields.get(index).toFormattedString(builder, options);
            }
            builder.append(" }");
            return;
        }

        builder.append(options.prefix()).append(NAME).append(System.lineSeparator());
        PrintOptions nested = options.nested();
        for (Field field : fields) {
            builder.append(nested.prefix());
            field.toFormattedString(builder, nested);
            builder.append(System.lineSeparator());
        }
    }

    @Override
    public String toString() {
        return toFormattedString(PrintOptions.DEFAULT);
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SecuritiesProgramTradingInformationPerIssueAggregatedMessage message)) {
            return false;
        }
        return fields.equals(message.fields);
    }

    @Override
    public int hashCode() {
        return fields.hashCode();
    }
}
