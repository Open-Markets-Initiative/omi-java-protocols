package omi.miax.miaxoptions.expressinterface.mei.v2_12.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.miax.miaxoptions.expressinterface.mei.v2_12.fields.ActionField;
import omi.miax.miaxoptions.expressinterface.mei.v2_12.fields.AllowableEngagementPercentageField;
import omi.miax.miaxoptions.expressinterface.mei.v2_12.fields.AwayMarketMakerOriginMultiplierField;
import omi.miax.miaxoptions.expressinterface.mei.v2_12.fields.BrokerDealerOriginMultiplierField;
import omi.miax.miaxoptions.expressinterface.mei.v2_12.fields.ClientMessageIdField;
import omi.miax.miaxoptions.expressinterface.mei.v2_12.fields.CountingPeriodField;
import omi.miax.miaxoptions.expressinterface.mei.v2_12.fields.FirmOriginMultiplierField;
import omi.miax.miaxoptions.expressinterface.mei.v2_12.fields.MarketMakerOriginMultiplierField;
import omi.miax.miaxoptions.expressinterface.mei.v2_12.fields.MpidField;
import omi.miax.miaxoptions.expressinterface.mei.v2_12.fields.NonPriorityCustomerOriginMultiplierField;
import omi.miax.miaxoptions.expressinterface.mei.v2_12.fields.PriorityCustomerOriginMultiplierField;
import omi.miax.miaxoptions.expressinterface.mei.v2_12.fields.UnderlyingSymbolField;
import omi.miax.miaxoptions.expressinterface.mei.v2_12.types.Field;
import omi.miax.miaxoptions.expressinterface.mei.v2_12.types.Message;
import omi.miax.miaxoptions.expressinterface.mei.v2_12.types.PrintOptions;

/**
 * Represents the SimpleArmSettingsUpdateRequest message from the ExpressInterface protocol.
 *
 * <p>Firms can use this message format to set up their ARM protection settings for each session. Changes to these settings can be made throughout the day.</p>
 */
public final class SimpleArmSettingsUpdateRequest implements Message {

    /**
     * This message's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 54;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Simple Arm Settings Update Request";

    /**
     * This message's declared padding runs, as {@code offset, length} pairs relative to the start of the message.
     *
     * <p>Only runs the specification declares as padding appear here. A gap between fields that is not listed is a layout defect, not padding.</p>
     */
    private static final int[] PADDING = { 38, 16 };

    /**
     * Unique message ID assigned by the firm
     */
    private final ClientMessageIdField clientMessageId = new ClientMessageIdField();

    /**
     * MIAX assigned ID of the Market Maker
     */
    private final MpidField mpid = new MpidField();

    /**
     * Action
     */
    private final ActionField action = new ActionField();

    /**
     * Stock Symbol for the option.
     */
    private final UnderlyingSymbolField underlyingSymbol = new UnderlyingSymbolField();

    /**
     * Percentage of quote size at which the Market Maker wants MIAX to trigger ARM protection for this underlying. Please refer to the rules for details of ARM. Maximum value is 65,535 (65,535%). See note below on minimum value.
     */
    private final AllowableEngagementPercentageField allowableEngagementPercentage = new AllowableEngagementPercentageField();

    /**
     * Duration (in number of milliseconds) in which Engagement percentage is calculated in order to determine if the MPID should be put on ARM protection for this underlying. Allowable Range: 100 to 15,000 milliseconds Must be a multiple of 100 milliseconds.
     */
    private final CountingPeriodField countingPeriod = new CountingPeriodField();

    /**
     * Contra side Market Maker Origin Multiplier. Valid range: Please see Regulatory Circular
     */
    private final MarketMakerOriginMultiplierField marketMakerOriginMultiplier = new MarketMakerOriginMultiplierField();

    /**
     * Contra side Away Market Maker Origin Multiplier. Valid values range: Please see Regulatory Circular
     */
    private final AwayMarketMakerOriginMultiplierField awayMarketMakerOriginMultiplier = new AwayMarketMakerOriginMultiplierField();

    /**
     * Contra side Broker Dealer Origin Multiplier. Valid range: Please see Regulatory Circular
     */
    private final BrokerDealerOriginMultiplierField brokerDealerOriginMultiplier = new BrokerDealerOriginMultiplierField();

    /**
     * Contra side Firm Origin Multiplier. Valid range: Please see Regulatory Circular
     */
    private final FirmOriginMultiplierField firmOriginMultiplier = new FirmOriginMultiplierField();

    /**
     * Contra side Priority Customer Origin Multiplier. Valid range: Please see Regulatory Circular
     */
    private final PriorityCustomerOriginMultiplierField priorityCustomerOriginMultiplier = new PriorityCustomerOriginMultiplierField();

    /**
     * Contra side Non-Priority Customer Origin Multiplier. Valid range: Please see Regulatory Circular
     */
    private final NonPriorityCustomerOriginMultiplierField nonPriorityCustomerOriginMultiplier = new NonPriorityCustomerOriginMultiplierField();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = List.of(clientMessageId, mpid, action, underlyingSymbol, allowableEngagementPercentage, countingPeriod, marketMakerOriginMultiplier, awayMarketMakerOriginMultiplier, brokerDealerOriginMultiplier, firmOriginMultiplier, priorityCustomerOriginMultiplier, nonPriorityCustomerOriginMultiplier);

    private byte[] buffer;

    private boolean decoded;

    /**
     * Unique message ID assigned by the firm
     *
     * @return the ClientMessageId field
     */
    public ClientMessageIdField clientMessageId() {
        return clientMessageId;
    }

    /**
     * MIAX assigned ID of the Market Maker
     *
     * @return the Mpid field
     */
    public MpidField mpid() {
        return mpid;
    }

    /**
     * Action
     *
     * @return the Action field
     */
    public ActionField action() {
        return action;
    }

    /**
     * Stock Symbol for the option.
     *
     * @return the UnderlyingSymbol field
     */
    public UnderlyingSymbolField underlyingSymbol() {
        return underlyingSymbol;
    }

    /**
     * Percentage of quote size at which the Market Maker wants MIAX to trigger ARM protection for this underlying. Please refer to the rules for details of ARM. Maximum value is 65,535 (65,535%). See note below on minimum value.
     *
     * @return the AllowableEngagementPercentage field
     */
    public AllowableEngagementPercentageField allowableEngagementPercentage() {
        return allowableEngagementPercentage;
    }

    /**
     * Duration (in number of milliseconds) in which Engagement percentage is calculated in order to determine if the MPID should be put on ARM protection for this underlying. Allowable Range: 100 to 15,000 milliseconds Must be a multiple of 100 milliseconds.
     *
     * @return the CountingPeriod field
     */
    public CountingPeriodField countingPeriod() {
        return countingPeriod;
    }

    /**
     * Contra side Market Maker Origin Multiplier. Valid range: Please see Regulatory Circular
     *
     * @return the MarketMakerOriginMultiplier field
     */
    public MarketMakerOriginMultiplierField marketMakerOriginMultiplier() {
        return marketMakerOriginMultiplier;
    }

    /**
     * Contra side Away Market Maker Origin Multiplier. Valid values range: Please see Regulatory Circular
     *
     * @return the AwayMarketMakerOriginMultiplier field
     */
    public AwayMarketMakerOriginMultiplierField awayMarketMakerOriginMultiplier() {
        return awayMarketMakerOriginMultiplier;
    }

    /**
     * Contra side Broker Dealer Origin Multiplier. Valid range: Please see Regulatory Circular
     *
     * @return the BrokerDealerOriginMultiplier field
     */
    public BrokerDealerOriginMultiplierField brokerDealerOriginMultiplier() {
        return brokerDealerOriginMultiplier;
    }

    /**
     * Contra side Firm Origin Multiplier. Valid range: Please see Regulatory Circular
     *
     * @return the FirmOriginMultiplier field
     */
    public FirmOriginMultiplierField firmOriginMultiplier() {
        return firmOriginMultiplier;
    }

    /**
     * Contra side Priority Customer Origin Multiplier. Valid range: Please see Regulatory Circular
     *
     * @return the PriorityCustomerOriginMultiplier field
     */
    public PriorityCustomerOriginMultiplierField priorityCustomerOriginMultiplier() {
        return priorityCustomerOriginMultiplier;
    }

    /**
     * Contra side Non-Priority Customer Origin Multiplier. Valid range: Please see Regulatory Circular
     *
     * @return the NonPriorityCustomerOriginMultiplier field
     */
    public NonPriorityCustomerOriginMultiplierField nonPriorityCustomerOriginMultiplier() {
        return nonPriorityCustomerOriginMultiplier;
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
        return PADDING.clone();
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
        if (!clientMessageId.parse(data, cursor)) {
            return false;
        }
        cursor += ClientMessageIdField.BYTE_LENGTH;
        if (!mpid.parse(data, cursor)) {
            return false;
        }
        cursor += MpidField.BYTE_LENGTH;
        if (!action.parse(data, cursor)) {
            return false;
        }
        cursor += ActionField.BYTE_LENGTH;
        if (!underlyingSymbol.parse(data, cursor)) {
            return false;
        }
        cursor += UnderlyingSymbolField.BYTE_LENGTH;
        if (!allowableEngagementPercentage.parse(data, cursor)) {
            return false;
        }
        cursor += AllowableEngagementPercentageField.BYTE_LENGTH;
        if (!countingPeriod.parse(data, cursor)) {
            return false;
        }
        cursor += CountingPeriodField.BYTE_LENGTH;
        if (!marketMakerOriginMultiplier.parse(data, cursor)) {
            return false;
        }
        cursor += MarketMakerOriginMultiplierField.BYTE_LENGTH;
        if (!awayMarketMakerOriginMultiplier.parse(data, cursor)) {
            return false;
        }
        cursor += AwayMarketMakerOriginMultiplierField.BYTE_LENGTH;
        if (!brokerDealerOriginMultiplier.parse(data, cursor)) {
            return false;
        }
        cursor += BrokerDealerOriginMultiplierField.BYTE_LENGTH;
        if (!firmOriginMultiplier.parse(data, cursor)) {
            return false;
        }
        cursor += FirmOriginMultiplierField.BYTE_LENGTH;
        if (!priorityCustomerOriginMultiplier.parse(data, cursor)) {
            return false;
        }
        cursor += PriorityCustomerOriginMultiplierField.BYTE_LENGTH;
        if (!nonPriorityCustomerOriginMultiplier.parse(data, cursor)) {
            return false;
        }
        cursor += NonPriorityCustomerOriginMultiplierField.BYTE_LENGTH;

        return true;
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, BYTE_LENGTH, data.length);
        int cursor = offset;
        cursor = clientMessageId.encode(data, cursor);
        cursor = mpid.encode(data, cursor);
        cursor = action.encode(data, cursor);
        cursor = underlyingSymbol.encode(data, cursor);
        cursor = allowableEngagementPercentage.encode(data, cursor);
        cursor = countingPeriod.encode(data, cursor);
        cursor = marketMakerOriginMultiplier.encode(data, cursor);
        cursor = awayMarketMakerOriginMultiplier.encode(data, cursor);
        cursor = brokerDealerOriginMultiplier.encode(data, cursor);
        cursor = firmOriginMultiplier.encode(data, cursor);
        cursor = priorityCustomerOriginMultiplier.encode(data, cursor);
        cursor = nonPriorityCustomerOriginMultiplier.encode(data, cursor);
        if (buffer != null && buffer.length >= 54) {
            System.arraycopy(buffer, 38, data, cursor, 16); // padding
        } else {
            Arrays.fill(data, cursor, cursor + 16, (byte) 0); // padding
        }
        cursor += 16;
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
            case "ClientMessageId" -> Optional.of(clientMessageId);
            case "Mpid" -> Optional.of(mpid);
            case "Action" -> Optional.of(action);
            case "UnderlyingSymbol" -> Optional.of(underlyingSymbol);
            case "AllowableEngagementPercentage" -> Optional.of(allowableEngagementPercentage);
            case "CountingPeriod" -> Optional.of(countingPeriod);
            case "MarketMakerOriginMultiplier" -> Optional.of(marketMakerOriginMultiplier);
            case "AwayMarketMakerOriginMultiplier" -> Optional.of(awayMarketMakerOriginMultiplier);
            case "BrokerDealerOriginMultiplier" -> Optional.of(brokerDealerOriginMultiplier);
            case "FirmOriginMultiplier" -> Optional.of(firmOriginMultiplier);
            case "PriorityCustomerOriginMultiplier" -> Optional.of(priorityCustomerOriginMultiplier);
            case "NonPriorityCustomerOriginMultiplier" -> Optional.of(nonPriorityCustomerOriginMultiplier);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof SimpleArmSettingsUpdateRequest message)) {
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
        if (!(other instanceof SimpleArmSettingsUpdateRequest message)) {
            return false;
        }
        return fields.equals(message.fields);
    }

    @Override
    public int hashCode() {
        return fields.hashCode();
    }
}
