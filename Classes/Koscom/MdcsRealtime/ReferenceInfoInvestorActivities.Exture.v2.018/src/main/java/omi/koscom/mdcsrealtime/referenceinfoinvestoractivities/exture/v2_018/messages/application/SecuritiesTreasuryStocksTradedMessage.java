package omi.koscom.mdcsrealtime.referenceinfoinvestoractivities.exture.v2_018.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.koscom.mdcsrealtime.referenceinfoinvestoractivities.exture.v2_018.fields.ADesignatedNumberForAnIssueField;
import omi.koscom.mdcsrealtime.referenceinfoinvestoractivities.exture.v2_018.fields.AskTreasuryStockDeclarationIdField;
import omi.koscom.mdcsrealtime.referenceinfoinvestoractivities.exture.v2_018.fields.BidTreasuryStockDeclarationIdField;
import omi.koscom.mdcsrealtime.referenceinfoinvestoractivities.exture.v2_018.fields.EndKeywordField;
import omi.koscom.mdcsrealtime.referenceinfoinvestoractivities.exture.v2_018.fields.IsinCodeField;
import omi.koscom.mdcsrealtime.referenceinfoinvestoractivities.exture.v2_018.fields.SessionIdField;
import omi.koscom.mdcsrealtime.referenceinfoinvestoractivities.exture.v2_018.fields.TradingPriceField;
import omi.koscom.mdcsrealtime.referenceinfoinvestoractivities.exture.v2_018.fields.TradingVolumeField;
import omi.koscom.mdcsrealtime.referenceinfoinvestoractivities.exture.v2_018.types.Field;
import omi.koscom.mdcsrealtime.referenceinfoinvestoractivities.exture.v2_018.types.Message;
import omi.koscom.mdcsrealtime.referenceinfoinvestoractivities.exture.v2_018.types.PrintOptions;

/**
 * Represents the SecuritiesTreasuryStocksTradedMessage message from the ReferenceInfoInvestorActivities protocol.
 *
 * <p>Treasury Stocks Traded Information. Real-time treasury-stock trade dissemination per issue.</p>
 */
public final class SecuritiesTreasuryStocksTradedMessage implements Message {

    /**
     * This message's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 52;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Securities Treasury Stocks Traded Message";

    /**
     * A Session is a subordinate concept of a Board and each session follows different trading methods and rules.
     */
    private final SessionIdField sessionId = new SessionIdField();

    /**
     * ISIN Code.
     */
    private final IsinCodeField isinCode = new IsinCodeField();

    /**
     * A designated number for each issue on a daily basis - Market(Information Product) : KOSPI(Securities A, Securities C), KOSDAQ(Securities B), KONEX(Securities B), Derivatives(DRV A), Spot Gold(Commodit.
     */
    private final ADesignatedNumberForAnIssueField aDesignatedNumberForAnIssue = new ADesignatedNumberForAnIssueField();

    /**
     * The price at which a security is currently selling in the market.
     */
    private final TradingPriceField tradingPrice = new TradingPriceField();

    /**
     * Trading volume.
     */
    private final TradingVolumeField tradingVolume = new TradingVolumeField();

    /**
     * Bid_Treasury Stock Declaration ID 0: N/A N: Treasury Stock_direct_general S: Treasury Stock_direct_stock options 1 - 99999 Treasury Stock_Trust(report sequence number).
     */
    private final BidTreasuryStockDeclarationIdField bidTreasuryStockDeclarationId = new BidTreasuryStockDeclarationIdField();

    /**
     * Ask_Treasury Stock Declaration ID 0: N/A N: Treasury Stock_direct_general S: Treasury Stock_direct_stock options 1 - 99999 Treasury Stock_Trust(report sequence number).
     */
    private final AskTreasuryStockDeclarationIdField askTreasuryStockDeclarationId = new AskTreasuryStockDeclarationIdField();

    /**
     * End of text sentinel (0xFF).
     */
    private final EndKeywordField endKeyword = new EndKeywordField();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = List.of(sessionId, isinCode, aDesignatedNumberForAnIssue, tradingPrice, tradingVolume, bidTreasuryStockDeclarationId, askTreasuryStockDeclarationId, endKeyword);

    private byte[] buffer;

    private boolean decoded;

    /**
     * A Session is a subordinate concept of a Board and each session follows different trading methods and rules.
     *
     * @return the SessionId field
     */
    public SessionIdField sessionId() {
        return sessionId;
    }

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
     * The price at which a security is currently selling in the market.
     *
     * @return the TradingPrice field
     */
    public TradingPriceField tradingPrice() {
        return tradingPrice;
    }

    /**
     * Trading volume.
     *
     * @return the TradingVolume field
     */
    public TradingVolumeField tradingVolume() {
        return tradingVolume;
    }

    /**
     * Bid_Treasury Stock Declaration ID 0: N/A N: Treasury Stock_direct_general S: Treasury Stock_direct_stock options 1 - 99999 Treasury Stock_Trust(report sequence number).
     *
     * @return the BidTreasuryStockDeclarationId field
     */
    public BidTreasuryStockDeclarationIdField bidTreasuryStockDeclarationId() {
        return bidTreasuryStockDeclarationId;
    }

    /**
     * Ask_Treasury Stock Declaration ID 0: N/A N: Treasury Stock_direct_general S: Treasury Stock_direct_stock options 1 - 99999 Treasury Stock_Trust(report sequence number).
     *
     * @return the AskTreasuryStockDeclarationId field
     */
    public AskTreasuryStockDeclarationIdField askTreasuryStockDeclarationId() {
        return askTreasuryStockDeclarationId;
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
        if (!sessionId.parse(data, cursor)) {
            return false;
        }
        cursor += SessionIdField.BYTE_LENGTH;
        if (!isinCode.parse(data, cursor)) {
            return false;
        }
        cursor += IsinCodeField.BYTE_LENGTH;
        if (!aDesignatedNumberForAnIssue.parse(data, cursor)) {
            return false;
        }
        cursor += ADesignatedNumberForAnIssueField.BYTE_LENGTH;
        if (!tradingPrice.parse(data, cursor)) {
            return false;
        }
        cursor += TradingPriceField.BYTE_LENGTH;
        if (!tradingVolume.parse(data, cursor)) {
            return false;
        }
        cursor += TradingVolumeField.BYTE_LENGTH;
        if (!bidTreasuryStockDeclarationId.parse(data, cursor)) {
            return false;
        }
        cursor += BidTreasuryStockDeclarationIdField.BYTE_LENGTH;
        if (!askTreasuryStockDeclarationId.parse(data, cursor)) {
            return false;
        }
        cursor += AskTreasuryStockDeclarationIdField.BYTE_LENGTH;
        return endKeyword.parse(data, cursor);
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, BYTE_LENGTH, data.length);
        int cursor = offset;
        cursor = sessionId.encode(data, cursor);
        cursor = isinCode.encode(data, cursor);
        cursor = aDesignatedNumberForAnIssue.encode(data, cursor);
        cursor = tradingPrice.encode(data, cursor);
        cursor = tradingVolume.encode(data, cursor);
        cursor = bidTreasuryStockDeclarationId.encode(data, cursor);
        cursor = askTreasuryStockDeclarationId.encode(data, cursor);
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
            case "SessionId" -> Optional.of(sessionId);
            case "IsinCode" -> Optional.of(isinCode);
            case "ADesignatedNumberForAnIssue" -> Optional.of(aDesignatedNumberForAnIssue);
            case "TradingPrice" -> Optional.of(tradingPrice);
            case "TradingVolume" -> Optional.of(tradingVolume);
            case "BidTreasuryStockDeclarationId" -> Optional.of(bidTreasuryStockDeclarationId);
            case "AskTreasuryStockDeclarationId" -> Optional.of(askTreasuryStockDeclarationId);
            case "EndKeyword" -> Optional.of(endKeyword);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof SecuritiesTreasuryStocksTradedMessage message)) {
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
        if (!(other instanceof SecuritiesTreasuryStocksTradedMessage message)) {
            return false;
        }
        return fields.equals(message.fields);
    }

    @Override
    public int hashCode() {
        return fields.hashCode();
    }
}
