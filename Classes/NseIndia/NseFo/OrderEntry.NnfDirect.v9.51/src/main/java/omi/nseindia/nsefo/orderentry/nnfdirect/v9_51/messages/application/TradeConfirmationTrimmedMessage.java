package omi.nseindia.nsefo.orderentry.nnfdirect.v9_51.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.stream.Stream;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_51.branches.GoodTillDate;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_51.fields.AccountNumberField;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_51.fields.ActivityTimeField;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_51.fields.ActivityTypeField;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_51.fields.AdditionalOrderFlagsField;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_51.fields.AlgoIdField;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_51.fields.BrokerIdField;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_51.fields.BuySellIndicatorField;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_51.fields.DisclosedVolumeField;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_51.fields.DisclosedVolumeRemainingField;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_51.fields.FillNumberField;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_51.fields.FillPriceField;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_51.fields.FillQuantityField;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_51.fields.LastActivityReferenceField;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_51.fields.LogTimeField;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_51.fields.OpenCloseField;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_51.fields.OriginalVolumeField;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_51.fields.PanField;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_51.fields.ParticipantField;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_51.fields.PriceField;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_51.fields.RemainingVolumeField;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_51.fields.ResponseOrderNumberField;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_51.fields.StOrderFlagsField;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_51.fields.Timestamp1DoubleField;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_51.fields.Timestamp2DoubleField;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_51.fields.TimestampField;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_51.fields.TokenField;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_51.fields.TradeBookTypeField;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_51.fields.TraderIdField;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_51.fields.VolumeFilledTodayField;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_51.structs.ContractDescTr;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_51.types.Field;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_51.types.Message;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_51.types.PrintOptions;

/**
 * Represents the TradeConfirmationTrimmedMessage message from the OrderEntry protocol.
 *
 * <p>Trimmed trade confirmation</p>
 */
public final class TradeConfirmationTrimmedMessage implements Message {

    /**
     * This message's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 228;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Trade Confirmation Trimmed Message";

    /**
     * This message's declared padding runs, as {@code offset, length} pairs relative to the start of the message.
     *
     * <p>Only runs the specification declares as padding appear here. A gap between fields that is not listed is a layout defect, not padding.</p>
     */
    private static final int[] PADDING = { 45, 1, 161, 1, 166, 2, 176, 52 };

    /**
     * Time the record was logged
     */
    private final LogTimeField logTime = new LogTimeField();

    /**
     * Trader Id of the connected user
     */
    private final TraderIdField traderId = new TraderIdField();

    /**
     * Time the record was generated
     */
    private final TimestampField timestampField = new TimestampField();

    /**
     * Time the message arrived at the host
     */
    private final Timestamp1DoubleField timestamp1Double = new Timestamp1DoubleField();

    /**
     * Number of the machine the packet came from
     */
    private final Timestamp2DoubleField timestamp2Double = new Timestamp2DoubleField();

    /**
     * Order number the confirmation relates to
     */
    private final ResponseOrderNumberField responseOrderNumber = new ResponseOrderNumberField();

    /**
     * Trading member Id
     */
    private final BrokerIdField brokerId = new BrokerIdField();

    /**
     * Account number the order is for
     */
    private final AccountNumberField accountNumber = new AccountNumberField();

    /**
     * Whether the order is a buy or a sell
     */
    private final BuySellIndicatorField buySellIndicator = new BuySellIndicatorField();

    /**
     * Original quantity of the order
     */
    private final OriginalVolumeField originalVolume = new OriginalVolumeField();

    /**
     * Quantity disclosed to the market
     */
    private final DisclosedVolumeField disclosedVolume = new DisclosedVolumeField();

    /**
     * Quantity still outstanding
     */
    private final RemainingVolumeField remainingVolume = new RemainingVolumeField();

    /**
     * Disclosed quantity still outstanding
     */
    private final DisclosedVolumeRemainingField disclosedVolumeRemaining = new DisclosedVolumeRemainingField();

    /**
     * New price of the order
     */
    private final PriceField price = new PriceField();

    /**
     * Terms attached to the order
     */
    private final StOrderFlagsField stOrderFlags = new StOrderFlagsField();

    /**
     * Number of the trade
     */
    private final FillNumberField fillNumber = new FillNumberField();

    /**
     * Quantity traded
     */
    private final FillQuantityField fillQuantity = new FillQuantityField();

    /**
     * Price the trade occurred at
     */
    private final FillPriceField fillPrice = new FillPriceField();

    /**
     * Quantity traded today
     */
    private final VolumeFilledTodayField volumeFilledToday = new VolumeFilledTodayField();

    /**
     * Type of activity being confirmed
     */
    private final ActivityTypeField activityType = new ActivityTypeField();

    /**
     * Time the activity occurred
     */
    private final ActivityTimeField activityTime = new ActivityTimeField();

    /**
     * Token number of the contract
     */
    private final TokenField token = new TokenField();

    /**
     * Whether the trade opens or closes a position
     */
    private final OpenCloseField openClose = new OpenCloseField();

    /**
     * Book the order belongs to
     */
    private final TradeBookTypeField tradeBookType = new TradeBookTypeField();

    /**
     * Participant the trade is for
     */
    private final ParticipantField participant = new ParticipantField();

    /**
     * Further terms attached to the order
     */
    private final AdditionalOrderFlagsField additionalOrderFlags = new AdditionalOrderFlagsField();

    /**
     * Permanent account number
     */
    private final PanField pan = new PanField();

    /**
     * Identifier of the algorithm that generated the order
     */
    private final AlgoIdField algoId = new AlgoIdField();

    /**
     * Reference of the last activity on the order
     */
    private final LastActivityReferenceField lastActivityReference = new LastActivityReferenceField();

    /**
     * Number of days a good till date order remains, from two to the maximum the market allows
     */
    private final GoodTillDate goodTillDate = new GoodTillDate();

    /**
     * CONTRACT_DESC_TR
     */
    private final ContractDescTr contractDescTr = new ContractDescTr();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = Stream.of(List.<Field>of(logTime), List.<Field>of(traderId), List.<Field>of(timestampField), List.<Field>of(timestamp1Double), List.<Field>of(timestamp2Double), List.<Field>of(responseOrderNumber), List.<Field>of(brokerId), List.<Field>of(accountNumber), List.<Field>of(buySellIndicator), List.<Field>of(originalVolume), List.<Field>of(disclosedVolume), List.<Field>of(remainingVolume), List.<Field>of(disclosedVolumeRemaining), List.<Field>of(price), List.<Field>of(stOrderFlags), List.<Field>of(fillNumber), List.<Field>of(fillQuantity), List.<Field>of(fillPrice), List.<Field>of(volumeFilledToday), List.<Field>of(activityType), List.<Field>of(activityTime), List.<Field>of(token), contractDescTr.fields(), List.<Field>of(openClose), List.<Field>of(tradeBookType), List.<Field>of(participant), List.<Field>of(additionalOrderFlags), List.<Field>of(pan), List.<Field>of(algoId), List.<Field>of(lastActivityReference)).flatMap(List::stream).toList();

    private byte[] buffer;

    private boolean decoded;

    /**
     * Time the record was logged
     *
     * @return the LogTime field
     */
    public LogTimeField logTime() {
        return logTime;
    }

    /**
     * Trader Id of the connected user
     *
     * @return the TraderId field
     */
    public TraderIdField traderId() {
        return traderId;
    }

    /**
     * Time the record was generated
     *
     * @return the Timestamp field
     */
    public TimestampField timestampField() {
        return timestampField;
    }

    /**
     * Time the message arrived at the host
     *
     * @return the Timestamp1Double field
     */
    public Timestamp1DoubleField timestamp1Double() {
        return timestamp1Double;
    }

    /**
     * Number of the machine the packet came from
     *
     * @return the Timestamp2Double field
     */
    public Timestamp2DoubleField timestamp2Double() {
        return timestamp2Double;
    }

    /**
     * Order number the confirmation relates to
     *
     * @return the ResponseOrderNumber field
     */
    public ResponseOrderNumberField responseOrderNumber() {
        return responseOrderNumber;
    }

    /**
     * Trading member Id
     *
     * @return the BrokerId field
     */
    public BrokerIdField brokerId() {
        return brokerId;
    }

    /**
     * Account number the order is for
     *
     * @return the AccountNumber field
     */
    public AccountNumberField accountNumber() {
        return accountNumber;
    }

    /**
     * Whether the order is a buy or a sell
     *
     * @return the BuySellIndicator field
     */
    public BuySellIndicatorField buySellIndicator() {
        return buySellIndicator;
    }

    /**
     * Original quantity of the order
     *
     * @return the OriginalVolume field
     */
    public OriginalVolumeField originalVolume() {
        return originalVolume;
    }

    /**
     * Quantity disclosed to the market
     *
     * @return the DisclosedVolume field
     */
    public DisclosedVolumeField disclosedVolume() {
        return disclosedVolume;
    }

    /**
     * Quantity still outstanding
     *
     * @return the RemainingVolume field
     */
    public RemainingVolumeField remainingVolume() {
        return remainingVolume;
    }

    /**
     * Disclosed quantity still outstanding
     *
     * @return the DisclosedVolumeRemaining field
     */
    public DisclosedVolumeRemainingField disclosedVolumeRemaining() {
        return disclosedVolumeRemaining;
    }

    /**
     * New price of the order
     *
     * @return the Price field
     */
    public PriceField price() {
        return price;
    }

    /**
     * Terms attached to the order
     *
     * @return the StOrderFlags field
     */
    public StOrderFlagsField stOrderFlags() {
        return stOrderFlags;
    }

    /**
     * Number of the trade
     *
     * @return the FillNumber field
     */
    public FillNumberField fillNumber() {
        return fillNumber;
    }

    /**
     * Quantity traded
     *
     * @return the FillQuantity field
     */
    public FillQuantityField fillQuantity() {
        return fillQuantity;
    }

    /**
     * Price the trade occurred at
     *
     * @return the FillPrice field
     */
    public FillPriceField fillPrice() {
        return fillPrice;
    }

    /**
     * Quantity traded today
     *
     * @return the VolumeFilledToday field
     */
    public VolumeFilledTodayField volumeFilledToday() {
        return volumeFilledToday;
    }

    /**
     * Type of activity being confirmed
     *
     * @return the ActivityType field
     */
    public ActivityTypeField activityType() {
        return activityType;
    }

    /**
     * Time the activity occurred
     *
     * @return the ActivityTime field
     */
    public ActivityTimeField activityTime() {
        return activityTime;
    }

    /**
     * Token number of the contract
     *
     * @return the Token field
     */
    public TokenField token() {
        return token;
    }

    /**
     * Whether the trade opens or closes a position
     *
     * @return the OpenClose field
     */
    public OpenCloseField openClose() {
        return openClose;
    }

    /**
     * Book the order belongs to
     *
     * @return the TradeBookType field
     */
    public TradeBookTypeField tradeBookType() {
        return tradeBookType;
    }

    /**
     * Participant the trade is for
     *
     * @return the Participant field
     */
    public ParticipantField participant() {
        return participant;
    }

    /**
     * Further terms attached to the order
     *
     * @return the AdditionalOrderFlags field
     */
    public AdditionalOrderFlagsField additionalOrderFlags() {
        return additionalOrderFlags;
    }

    /**
     * Permanent account number
     *
     * @return the Pan field
     */
    public PanField pan() {
        return pan;
    }

    /**
     * Identifier of the algorithm that generated the order
     *
     * @return the AlgoId field
     */
    public AlgoIdField algoId() {
        return algoId;
    }

    /**
     * Reference of the last activity on the order
     *
     * @return the LastActivityReference field
     */
    public LastActivityReferenceField lastActivityReference() {
        return lastActivityReference;
    }

    /**
     * Number of days a good till date order remains, from two to the maximum the market allows
     *
     * @return the GoodTillDate record
     */
    public GoodTillDate goodTillDate() {
        return goodTillDate;
    }

    /**
     * CONTRACT_DESC_TR
     *
     * @return the ContractDescTr record
     */
    public ContractDescTr contractDescTr() {
        return contractDescTr;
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
        if (!logTime.parse(data, cursor)) {
            return false;
        }
        cursor += LogTimeField.BYTE_LENGTH;
        if (!traderId.parse(data, cursor)) {
            return false;
        }
        cursor += TraderIdField.BYTE_LENGTH;
        if (!timestampField.parse(data, cursor)) {
            return false;
        }
        cursor += TimestampField.BYTE_LENGTH;
        if (!timestamp1Double.parse(data, cursor)) {
            return false;
        }
        cursor += Timestamp1DoubleField.BYTE_LENGTH;
        if (!timestamp2Double.parse(data, cursor)) {
            return false;
        }
        cursor += Timestamp2DoubleField.BYTE_LENGTH;
        if (!responseOrderNumber.parse(data, cursor)) {
            return false;
        }
        cursor += ResponseOrderNumberField.BYTE_LENGTH;
        if (!brokerId.parse(data, cursor)) {
            return false;
        }
        cursor += BrokerIdField.BYTE_LENGTH;
        cursor += 1; // padding
        if (!accountNumber.parse(data, cursor)) {
            return false;
        }
        cursor += AccountNumberField.BYTE_LENGTH;
        if (!buySellIndicator.parse(data, cursor)) {
            return false;
        }
        cursor += BuySellIndicatorField.BYTE_LENGTH;
        if (!originalVolume.parse(data, cursor)) {
            return false;
        }
        cursor += OriginalVolumeField.BYTE_LENGTH;
        if (!disclosedVolume.parse(data, cursor)) {
            return false;
        }
        cursor += DisclosedVolumeField.BYTE_LENGTH;
        if (!remainingVolume.parse(data, cursor)) {
            return false;
        }
        cursor += RemainingVolumeField.BYTE_LENGTH;
        if (!disclosedVolumeRemaining.parse(data, cursor)) {
            return false;
        }
        cursor += DisclosedVolumeRemainingField.BYTE_LENGTH;
        if (!price.parse(data, cursor)) {
            return false;
        }
        cursor += PriceField.BYTE_LENGTH;
        if (!stOrderFlags.parse(data, cursor)) {
            return false;
        }
        cursor += StOrderFlagsField.BYTE_LENGTH;
        if (!goodTillDate.parseFrom(data, cursor, end - 144)) {
            return false;
        }
        cursor += goodTillDate.byteLength();
        if (!fillNumber.parse(data, cursor)) {
            return false;
        }
        cursor += FillNumberField.BYTE_LENGTH;
        if (!fillQuantity.parse(data, cursor)) {
            return false;
        }
        cursor += FillQuantityField.BYTE_LENGTH;
        if (!fillPrice.parse(data, cursor)) {
            return false;
        }
        cursor += FillPriceField.BYTE_LENGTH;
        if (!volumeFilledToday.parse(data, cursor)) {
            return false;
        }
        cursor += VolumeFilledTodayField.BYTE_LENGTH;
        if (!activityType.parse(data, cursor)) {
            return false;
        }
        cursor += ActivityTypeField.BYTE_LENGTH;
        if (!activityTime.parse(data, cursor)) {
            return false;
        }
        cursor += ActivityTimeField.BYTE_LENGTH;
        if (!token.parse(data, cursor)) {
            return false;
        }
        cursor += TokenField.BYTE_LENGTH;
        if (!contractDescTr.parseFrom(data, cursor, end - 92)) {
            return false;
        }
        cursor += contractDescTr.byteLength();
        if (!openClose.parse(data, cursor)) {
            return false;
        }
        cursor += OpenCloseField.BYTE_LENGTH;
        if (!tradeBookType.parse(data, cursor)) {
            return false;
        }
        cursor += TradeBookTypeField.BYTE_LENGTH;
        if (!participant.parse(data, cursor)) {
            return false;
        }
        cursor += ParticipantField.BYTE_LENGTH;
        if (!additionalOrderFlags.parse(data, cursor)) {
            return false;
        }
        cursor += AdditionalOrderFlagsField.BYTE_LENGTH;
        if (!pan.parse(data, cursor)) {
            return false;
        }
        cursor += PanField.BYTE_LENGTH;
        cursor += 1; // padding
        if (!algoId.parse(data, cursor)) {
            return false;
        }
        cursor += AlgoIdField.BYTE_LENGTH;
        cursor += 2; // padding
        if (!lastActivityReference.parse(data, cursor)) {
            return false;
        }
        cursor += LastActivityReferenceField.BYTE_LENGTH;

        return true;
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, BYTE_LENGTH, data.length);
        int cursor = offset;
        cursor = logTime.encode(data, cursor);
        cursor = traderId.encode(data, cursor);
        cursor = timestampField.encode(data, cursor);
        cursor = timestamp1Double.encode(data, cursor);
        cursor = timestamp2Double.encode(data, cursor);
        cursor = responseOrderNumber.encode(data, cursor);
        cursor = brokerId.encode(data, cursor);
        if (buffer != null && buffer.length >= 46) {
            System.arraycopy(buffer, 45, data, cursor, 1); // padding
        } else {
            Arrays.fill(data, cursor, cursor + 1, (byte) 0); // padding
        }
        cursor += 1;
        cursor = accountNumber.encode(data, cursor);
        cursor = buySellIndicator.encode(data, cursor);
        cursor = originalVolume.encode(data, cursor);
        cursor = disclosedVolume.encode(data, cursor);
        cursor = remainingVolume.encode(data, cursor);
        cursor = disclosedVolumeRemaining.encode(data, cursor);
        cursor = price.encode(data, cursor);
        cursor = stOrderFlags.encode(data, cursor);
        cursor = goodTillDate.encode(data, cursor);
        cursor = fillNumber.encode(data, cursor);
        cursor = fillQuantity.encode(data, cursor);
        cursor = fillPrice.encode(data, cursor);
        cursor = volumeFilledToday.encode(data, cursor);
        cursor = activityType.encode(data, cursor);
        cursor = activityTime.encode(data, cursor);
        cursor = token.encode(data, cursor);
        cursor = contractDescTr.encode(data, cursor);
        cursor = openClose.encode(data, cursor);
        cursor = tradeBookType.encode(data, cursor);
        cursor = participant.encode(data, cursor);
        cursor = additionalOrderFlags.encode(data, cursor);
        cursor = pan.encode(data, cursor);
        if (buffer != null && buffer.length >= 162) {
            System.arraycopy(buffer, 161, data, cursor, 1); // padding
        } else {
            Arrays.fill(data, cursor, cursor + 1, (byte) 0); // padding
        }
        cursor += 1;
        cursor = algoId.encode(data, cursor);
        if (buffer != null && buffer.length >= 168) {
            System.arraycopy(buffer, 166, data, cursor, 2); // padding
        } else {
            Arrays.fill(data, cursor, cursor + 2, (byte) 0); // padding
        }
        cursor += 2;
        cursor = lastActivityReference.encode(data, cursor);
        if (buffer != null && buffer.length >= 228) {
            System.arraycopy(buffer, 176, data, cursor, 52); // padding
        } else {
            Arrays.fill(data, cursor, cursor + 52, (byte) 0); // padding
        }
        cursor += 52;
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
        goodTillDate.clear();
        contractDescTr.clear();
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
        return goodTillDate.isRecognized();
    }

    @Override
    public boolean isValid() {
        for (Field field : fields) {
            if (!field.isValid()) {
                return false;
            }
        }
        if (!goodTillDate.isValid()) {
            return false;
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
            case "LogTime" -> Optional.of(logTime);
            case "TraderId" -> Optional.of(traderId);
            case "Timestamp" -> Optional.of(timestampField);
            case "Timestamp1Double" -> Optional.of(timestamp1Double);
            case "Timestamp2Double" -> Optional.of(timestamp2Double);
            case "ResponseOrderNumber" -> Optional.of(responseOrderNumber);
            case "BrokerId" -> Optional.of(brokerId);
            case "AccountNumber" -> Optional.of(accountNumber);
            case "BuySellIndicator" -> Optional.of(buySellIndicator);
            case "OriginalVolume" -> Optional.of(originalVolume);
            case "DisclosedVolume" -> Optional.of(disclosedVolume);
            case "RemainingVolume" -> Optional.of(remainingVolume);
            case "DisclosedVolumeRemaining" -> Optional.of(disclosedVolumeRemaining);
            case "Price" -> Optional.of(price);
            case "StOrderFlags" -> Optional.of(stOrderFlags);
            case "FillNumber" -> Optional.of(fillNumber);
            case "FillQuantity" -> Optional.of(fillQuantity);
            case "FillPrice" -> Optional.of(fillPrice);
            case "VolumeFilledToday" -> Optional.of(volumeFilledToday);
            case "ActivityType" -> Optional.of(activityType);
            case "ActivityTime" -> Optional.of(activityTime);
            case "Token" -> Optional.of(token);
            case "OpenClose" -> Optional.of(openClose);
            case "TradeBookType" -> Optional.of(tradeBookType);
            case "Participant" -> Optional.of(participant);
            case "AdditionalOrderFlags" -> Optional.of(additionalOrderFlags);
            case "Pan" -> Optional.of(pan);
            case "AlgoId" -> Optional.of(algoId);
            case "LastActivityReference" -> Optional.of(lastActivityReference);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof TradeConfirmationTrimmedMessage message)) {
            return List.of();
        }
        List<Field> changed = new ArrayList<>();
        for (int index = 0; index < fields.size(); index++) {
            if (!fields.get(index).equals(message.fields.get(index))) {
                changed.add(fields.get(index));
            }
        }
        changed.addAll(goodTillDate.diffFields(message.goodTillDate));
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
            builder.append(", ");
            goodTillDate.toFormattedString(builder, options);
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
        goodTillDate.toFormattedString(builder, nested);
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
        if (!(other instanceof TradeConfirmationTrimmedMessage message)) {
            return false;
        }
        return fields.equals(message.fields) && goodTillDate.equals(message.goodTillDate);
    }

    @Override
    public int hashCode() {
        return Objects.hash(fields, goodTillDate);
    }
}
