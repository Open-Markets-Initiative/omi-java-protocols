package omi.nseindia.nseix.orderentry.nnfdirect.v1_12.structs;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.stream.Stream;
import omi.nseindia.nseix.orderentry.nnfdirect.v1_12.branches.GoodTillDate;
import omi.nseindia.nseix.orderentry.nnfdirect.v1_12.fields.AccountNumberField;
import omi.nseindia.nseix.orderentry.nnfdirect.v1_12.fields.AdditionalOrderFlagsField;
import omi.nseindia.nseix.orderentry.nnfdirect.v1_12.fields.BookTypeField;
import omi.nseindia.nseix.orderentry.nnfdirect.v1_12.fields.BranchIdField;
import omi.nseindia.nseix.orderentry.nnfdirect.v1_12.fields.BrokerIdField;
import omi.nseindia.nseix.orderentry.nnfdirect.v1_12.fields.BuySellIndicatorField;
import omi.nseindia.nseix.orderentry.nnfdirect.v1_12.fields.COrdFillerField;
import omi.nseindia.nseix.orderentry.nnfdirect.v1_12.fields.CloseoutFlagField;
import omi.nseindia.nseix.orderentry.nnfdirect.v1_12.fields.CompetitorPeriodField;
import omi.nseindia.nseix.orderentry.nnfdirect.v1_12.fields.CounterPartyBrokerIdField;
import omi.nseindia.nseix.orderentry.nnfdirect.v1_12.fields.DisclosedVolumeField;
import omi.nseindia.nseix.orderentry.nnfdirect.v1_12.fields.DisclosedVolumeRemainingField;
import omi.nseindia.nseix.orderentry.nnfdirect.v1_12.fields.EchoBackField;
import omi.nseindia.nseix.orderentry.nnfdirect.v1_12.fields.EntryDateTimeField;
import omi.nseindia.nseix.orderentry.nnfdirect.v1_12.fields.GiveupFlagField;
import omi.nseindia.nseix.orderentry.nnfdirect.v1_12.fields.LastActivityReferenceField;
import omi.nseindia.nseix.orderentry.nnfdirect.v1_12.fields.LastModifiedField;
import omi.nseindia.nseix.orderentry.nnfdirect.v1_12.fields.MinimumFillAonVolumeField;
import omi.nseindia.nseix.orderentry.nnfdirect.v1_12.fields.MktReplayField;
import omi.nseindia.nseix.orderentry.nnfdirect.v1_12.fields.ModifiedCancelledByField;
import omi.nseindia.nseix.orderentry.nnfdirect.v1_12.fields.NnfFieldField;
import omi.nseindia.nseix.orderentry.nnfdirect.v1_12.fields.OpenCloseField;
import omi.nseindia.nseix.orderentry.nnfdirect.v1_12.fields.OrderNumberField;
import omi.nseindia.nseix.orderentry.nnfdirect.v1_12.fields.OrderTypeField;
import omi.nseindia.nseix.orderentry.nnfdirect.v1_12.fields.ParticipantTypeField;
import omi.nseindia.nseix.orderentry.nnfdirect.v1_12.fields.PriceField;
import omi.nseindia.nseix.orderentry.nnfdirect.v1_12.fields.ProClientIndicatorField;
import omi.nseindia.nseix.orderentry.nnfdirect.v1_12.fields.ReasonCodeField;
import omi.nseindia.nseix.orderentry.nnfdirect.v1_12.fields.ReferenceField;
import omi.nseindia.nseix.orderentry.nnfdirect.v1_12.fields.SettlementPeriodField;
import omi.nseindia.nseix.orderentry.nnfdirect.v1_12.fields.SettlorField;
import omi.nseindia.nseix.orderentry.nnfdirect.v1_12.fields.SolicitorPeriodField;
import omi.nseindia.nseix.orderentry.nnfdirect.v1_12.fields.StOrderFlagsField;
import omi.nseindia.nseix.orderentry.nnfdirect.v1_12.fields.TokenNoField;
import omi.nseindia.nseix.orderentry.nnfdirect.v1_12.fields.TotalVolumeRemainingField;
import omi.nseindia.nseix.orderentry.nnfdirect.v1_12.fields.TraderIdField;
import omi.nseindia.nseix.orderentry.nnfdirect.v1_12.fields.TriggerPriceField;
import omi.nseindia.nseix.orderentry.nnfdirect.v1_12.fields.VolumeField;
import omi.nseindia.nseix.orderentry.nnfdirect.v1_12.fields.VolumeFilledTodayField;
import omi.nseindia.nseix.orderentry.nnfdirect.v1_12.structs.ContractDesc;
import omi.nseindia.nseix.orderentry.nnfdirect.v1_12.types.Field;
import omi.nseindia.nseix.orderentry.nnfdirect.v1_12.types.GroupEntry;
import omi.nseindia.nseix.orderentry.nnfdirect.v1_12.types.PrintOptions;

/**
 * The OrderEntryBody record a message holds.
 *
 * <p>Order Entry Body</p>
 */
public final class OrderEntryBody implements GroupEntry {

    /**
     * This entry's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 276;

    /**
     * This entry's declared name.
     */
    public static final String NAME = "OrderEntryBody";

    /**
     * This entry's declared padding runs, as {@code offset, length} pairs relative to the start of the entry.
     *
     * <p>Only runs the specification declares as padding appear here. A gap between fields that is not listed is a layout defect, not padding.</p>
     */
    private static final int[] PADDING = { 1, 1, 7, 1, 10, 4, 51, 1, 52, 2, 55, 1, 224, 52 };

    /**
     * Type of participant, not applicable for regular lot orders
     */
    private final ParticipantTypeField participantType = new ParticipantTypeField();

    /**
     * Default competitor period for an auction
     */
    private final CompetitorPeriodField competitorPeriod = new CompetitorPeriodField();

    /**
     * Default solicitor period for an auction
     */
    private final SolicitorPeriodField solicitorPeriod = new SolicitorPeriodField();

    /**
     * Who modified or cancelled the order
     */
    private final ModifiedCancelledByField modifiedCancelledBy = new ModifiedCancelledByField();

    /**
     * Reason the give up was rejected
     */
    private final ReasonCodeField reasonCode = new ReasonCodeField();

    /**
     * Token number of the contract the order was placed on
     */
    private final TokenNoField tokenNo = new TokenNoField();

    /**
     * Counter party trading member Id of a negotiated order
     */
    private final CounterPartyBrokerIdField counterPartyBrokerId = new CounterPartyBrokerIdField();

    /**
     * Whether the order closes out a position of a broker in closeout
     */
    private final CloseoutFlagField closeoutFlag = new CloseoutFlagField();

    /**
     * Type of the order
     */
    private final OrderTypeField orderType = new OrderTypeField();

    /**
     * Order number of the order to be modified
     */
    private final OrderNumberField orderNumber = new OrderNumberField();

    /**
     * Account number or client code
     */
    private final AccountNumberField accountNumber = new AccountNumberField();

    /**
     * Book type of the counter order
     */
    private final BookTypeField bookType = new BookTypeField();

    /**
     * Whether the order is a buy or a sell
     */
    private final BuySellIndicatorField buySellIndicator = new BuySellIndicatorField();

    /**
     * Quantity disclosed to the market
     */
    private final DisclosedVolumeField disclosedVolume = new DisclosedVolumeField();

    /**
     * Disclosed volume remaining after the trades
     */
    private final DisclosedVolumeRemainingField disclosedVolumeRemaining = new DisclosedVolumeRemainingField();

    /**
     * Total quantity still outstanding
     */
    private final TotalVolumeRemainingField totalVolumeRemaining = new TotalVolumeRemainingField();

    /**
     * Latest image of the order's volume
     */
    private final VolumeField volume = new VolumeField();

    /**
     * Quantity traded today
     */
    private final VolumeFilledTodayField volumeFilledToday = new VolumeFilledTodayField();

    /**
     * New price of the order, zero to make it a market order
     */
    private final PriceField price = new PriceField();

    /**
     * Price at which a stop loss order triggers
     */
    private final TriggerPriceField triggerPrice = new TriggerPriceField();

    /**
     * Time the order entered the system
     */
    private final EntryDateTimeField entryDateTime = new EntryDateTimeField();

    /**
     * Minimum quantity that must be filled
     */
    private final MinimumFillAonVolumeField minimumFillAonVolume = new MinimumFillAonVolumeField();

    /**
     * Last modified time received on the last response for the order
     */
    private final LastModifiedField lastModified = new LastModifiedField();

    /**
     * Terms attached to the order
     */
    private final StOrderFlagsField stOrderFlags = new StOrderFlagsField();

    /**
     * Branch Id of the trading member
     */
    private final BranchIdField branchId = new BranchIdField();

    /**
     * Connected user's trader Id, which the order must belong to
     */
    private final TraderIdField traderId = new TraderIdField();

    /**
     * Trading member Id
     */
    private final BrokerIdField brokerId = new BrokerIdField();

    /**
     * Filler
     */
    private final COrdFillerField cOrdFiller = new COrdFillerField();

    /**
     * Whether the trade opens or closes a position
     */
    private final OpenCloseField openClose = new OpenCloseField();

    /**
     * Participant responsible for settling the trades
     */
    private final SettlorField settlor = new SettlorField();

    /**
     * Whether the order is a client order or the broker's own
     */
    private final ProClientIndicatorField proClientIndicator = new ProClientIndicatorField();

    /**
     * Number of days in a settlement cycle
     */
    private final SettlementPeriodField settlementPeriod = new SettlementPeriodField();

    /**
     * Further terms attached to the order
     */
    private final AdditionalOrderFlagsField additionalOrderFlags = new AdditionalOrderFlagsField();

    /**
     * Give up flag
     */
    private final GiveupFlagField giveupFlag = new GiveupFlagField();

    /**
     * Free for the front end to use
     */
    private final ReferenceField reference = new ReferenceField();

    /**
     * Fifteen digit Non Neat front end identifier supplied by the member
     */
    private final NnfFieldField nnfField = new NnfFieldField();

    /**
     * Market replay, zero when sending to the host
     */
    private final MktReplayField mktReplay = new MktReplayField();

    /**
     * Echo back field, carrying the algo Id in bytes 11 to 14
     */
    private final EchoBackField echoBack = new EchoBackField();

    /**
     * Last activity reference received for the order
     */
    private final LastActivityReferenceField lastActivityReference = new LastActivityReferenceField();

    /**
     * CONTRACT_DESC
     */
    private final ContractDesc contractDesc = new ContractDesc();

    /**
     * Good till date, as a number of days or as a date in seconds since midnight January 1, 1980
     */
    private final GoodTillDate goodTillDate = new GoodTillDate();

    /**
     * This entry's fields, in wire order.
     */
    private final List<Field> fields = Stream.of(List.<Field>of(participantType), List.<Field>of(competitorPeriod), List.<Field>of(solicitorPeriod), List.<Field>of(modifiedCancelledBy), List.<Field>of(reasonCode), List.<Field>of(tokenNo), contractDesc.fields(), List.<Field>of(counterPartyBrokerId), List.<Field>of(closeoutFlag), List.<Field>of(orderType), List.<Field>of(orderNumber), List.<Field>of(accountNumber), List.<Field>of(bookType), List.<Field>of(buySellIndicator), List.<Field>of(disclosedVolume), List.<Field>of(disclosedVolumeRemaining), List.<Field>of(totalVolumeRemaining), List.<Field>of(volume), List.<Field>of(volumeFilledToday), List.<Field>of(price), List.<Field>of(triggerPrice), List.<Field>of(entryDateTime), List.<Field>of(minimumFillAonVolume), List.<Field>of(lastModified), List.<Field>of(stOrderFlags), List.<Field>of(branchId), List.<Field>of(traderId), List.<Field>of(brokerId), List.<Field>of(cOrdFiller), List.<Field>of(openClose), List.<Field>of(settlor), List.<Field>of(proClientIndicator), List.<Field>of(settlementPeriod), List.<Field>of(additionalOrderFlags), List.<Field>of(giveupFlag), List.<Field>of(reference), List.<Field>of(nnfField), List.<Field>of(mktReplay), List.<Field>of(echoBack), List.<Field>of(lastActivityReference)).flatMap(List::stream).toList();

    private byte[] buffer;

    private boolean decoded;

    /**
     * Type of participant, not applicable for regular lot orders
     *
     * @return the ParticipantType field
     */
    public ParticipantTypeField participantType() {
        return participantType;
    }

    /**
     * Default competitor period for an auction
     *
     * @return the CompetitorPeriod field
     */
    public CompetitorPeriodField competitorPeriod() {
        return competitorPeriod;
    }

    /**
     * Default solicitor period for an auction
     *
     * @return the SolicitorPeriod field
     */
    public SolicitorPeriodField solicitorPeriod() {
        return solicitorPeriod;
    }

    /**
     * Who modified or cancelled the order
     *
     * @return the ModifiedCancelledBy field
     */
    public ModifiedCancelledByField modifiedCancelledBy() {
        return modifiedCancelledBy;
    }

    /**
     * Reason the give up was rejected
     *
     * @return the ReasonCode field
     */
    public ReasonCodeField reasonCode() {
        return reasonCode;
    }

    /**
     * Token number of the contract the order was placed on
     *
     * @return the TokenNo field
     */
    public TokenNoField tokenNo() {
        return tokenNo;
    }

    /**
     * Counter party trading member Id of a negotiated order
     *
     * @return the CounterPartyBrokerId field
     */
    public CounterPartyBrokerIdField counterPartyBrokerId() {
        return counterPartyBrokerId;
    }

    /**
     * Whether the order closes out a position of a broker in closeout
     *
     * @return the CloseoutFlag field
     */
    public CloseoutFlagField closeoutFlag() {
        return closeoutFlag;
    }

    /**
     * Type of the order
     *
     * @return the OrderType field
     */
    public OrderTypeField orderType() {
        return orderType;
    }

    /**
     * Order number of the order to be modified
     *
     * @return the OrderNumber field
     */
    public OrderNumberField orderNumber() {
        return orderNumber;
    }

    /**
     * Account number or client code
     *
     * @return the AccountNumber field
     */
    public AccountNumberField accountNumber() {
        return accountNumber;
    }

    /**
     * Book type of the counter order
     *
     * @return the BookType field
     */
    public BookTypeField bookType() {
        return bookType;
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
     * Quantity disclosed to the market
     *
     * @return the DisclosedVolume field
     */
    public DisclosedVolumeField disclosedVolume() {
        return disclosedVolume;
    }

    /**
     * Disclosed volume remaining after the trades
     *
     * @return the DisclosedVolumeRemaining field
     */
    public DisclosedVolumeRemainingField disclosedVolumeRemaining() {
        return disclosedVolumeRemaining;
    }

    /**
     * Total quantity still outstanding
     *
     * @return the TotalVolumeRemaining field
     */
    public TotalVolumeRemainingField totalVolumeRemaining() {
        return totalVolumeRemaining;
    }

    /**
     * Latest image of the order's volume
     *
     * @return the Volume field
     */
    public VolumeField volume() {
        return volume;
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
     * New price of the order, zero to make it a market order
     *
     * @return the Price field
     */
    public PriceField price() {
        return price;
    }

    /**
     * Price at which a stop loss order triggers
     *
     * @return the TriggerPrice field
     */
    public TriggerPriceField triggerPrice() {
        return triggerPrice;
    }

    /**
     * Time the order entered the system
     *
     * @return the EntryDateTime field
     */
    public EntryDateTimeField entryDateTime() {
        return entryDateTime;
    }

    /**
     * Minimum quantity that must be filled
     *
     * @return the MinimumFillAonVolume field
     */
    public MinimumFillAonVolumeField minimumFillAonVolume() {
        return minimumFillAonVolume;
    }

    /**
     * Last modified time received on the last response for the order
     *
     * @return the LastModified field
     */
    public LastModifiedField lastModified() {
        return lastModified;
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
     * Branch Id of the trading member
     *
     * @return the BranchId field
     */
    public BranchIdField branchId() {
        return branchId;
    }

    /**
     * Connected user's trader Id, which the order must belong to
     *
     * @return the TraderId field
     */
    public TraderIdField traderId() {
        return traderId;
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
     * Filler
     *
     * @return the COrdFiller field
     */
    public COrdFillerField cOrdFiller() {
        return cOrdFiller;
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
     * Participant responsible for settling the trades
     *
     * @return the Settlor field
     */
    public SettlorField settlor() {
        return settlor;
    }

    /**
     * Whether the order is a client order or the broker's own
     *
     * @return the ProClientIndicator field
     */
    public ProClientIndicatorField proClientIndicator() {
        return proClientIndicator;
    }

    /**
     * Number of days in a settlement cycle
     *
     * @return the SettlementPeriod field
     */
    public SettlementPeriodField settlementPeriod() {
        return settlementPeriod;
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
     * Give up flag
     *
     * @return the GiveupFlag field
     */
    public GiveupFlagField giveupFlag() {
        return giveupFlag;
    }

    /**
     * Free for the front end to use
     *
     * @return the Reference field
     */
    public ReferenceField reference() {
        return reference;
    }

    /**
     * Fifteen digit Non Neat front end identifier supplied by the member
     *
     * @return the NnfField field
     */
    public NnfFieldField nnfField() {
        return nnfField;
    }

    /**
     * Market replay, zero when sending to the host
     *
     * @return the MktReplay field
     */
    public MktReplayField mktReplay() {
        return mktReplay;
    }

    /**
     * Echo back field, carrying the algo Id in bytes 11 to 14
     *
     * @return the EchoBack field
     */
    public EchoBackField echoBack() {
        return echoBack;
    }

    /**
     * Last activity reference received for the order
     *
     * @return the LastActivityReference field
     */
    public LastActivityReferenceField lastActivityReference() {
        return lastActivityReference;
    }

    /**
     * CONTRACT_DESC
     *
     * @return the ContractDesc record
     */
    public ContractDesc contractDesc() {
        return contractDesc;
    }

    /**
     * Good till date, as a number of days or as a date in seconds since midnight January 1, 1980
     *
     * @return the GoodTillDate record
     */
    public GoodTillDate goodTillDate() {
        return goodTillDate;
    }

    @Override
    public int byteLength() {
        return BYTE_LENGTH;
    }

    /**
     * Returns this entry's declared padding runs, as consecutive offset and length pairs relative to the start of the entry.
     *
     * <p>Padding carries no value: decode advances over it, and encode writes back what decode received, or zero for a entry assembled from values. Use this to check a received entry's padding where the specification constrains it, or to render a byte map of the layout.</p>
     *
     * @return the padding runs, empty when the layout has none
     */
    public static int[] padding() {
        return PADDING.clone();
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
        if (!participantType.parse(data, cursor)) {
            return false;
        }
        cursor += ParticipantTypeField.BYTE_LENGTH;
        cursor += 1; // padding
        if (!competitorPeriod.parse(data, cursor)) {
            return false;
        }
        cursor += CompetitorPeriodField.BYTE_LENGTH;
        if (!solicitorPeriod.parse(data, cursor)) {
            return false;
        }
        cursor += SolicitorPeriodField.BYTE_LENGTH;
        if (!modifiedCancelledBy.parse(data, cursor)) {
            return false;
        }
        cursor += ModifiedCancelledByField.BYTE_LENGTH;
        cursor += 1; // padding
        if (!reasonCode.parse(data, cursor)) {
            return false;
        }
        cursor += ReasonCodeField.BYTE_LENGTH;
        cursor += 4; // padding
        if (!tokenNo.parse(data, cursor)) {
            return false;
        }
        cursor += TokenNoField.BYTE_LENGTH;
        if (!contractDesc.parseFrom(data, cursor, end - 230)) {
            return false;
        }
        cursor += contractDesc.byteLength();
        if (!counterPartyBrokerId.parse(data, cursor)) {
            return false;
        }
        cursor += CounterPartyBrokerIdField.BYTE_LENGTH;
        cursor += 3; // padding
        if (!closeoutFlag.parse(data, cursor)) {
            return false;
        }
        cursor += CloseoutFlagField.BYTE_LENGTH;
        cursor += 1; // padding
        if (!orderType.parse(data, cursor)) {
            return false;
        }
        cursor += OrderTypeField.BYTE_LENGTH;
        if (!orderNumber.parse(data, cursor)) {
            return false;
        }
        cursor += OrderNumberField.BYTE_LENGTH;
        if (!accountNumber.parse(data, cursor)) {
            return false;
        }
        cursor += AccountNumberField.BYTE_LENGTH;
        if (!bookType.parse(data, cursor)) {
            return false;
        }
        cursor += BookTypeField.BYTE_LENGTH;
        if (!buySellIndicator.parse(data, cursor)) {
            return false;
        }
        cursor += BuySellIndicatorField.BYTE_LENGTH;
        if (!disclosedVolume.parse(data, cursor)) {
            return false;
        }
        cursor += DisclosedVolumeField.BYTE_LENGTH;
        if (!disclosedVolumeRemaining.parse(data, cursor)) {
            return false;
        }
        cursor += DisclosedVolumeRemainingField.BYTE_LENGTH;
        if (!totalVolumeRemaining.parse(data, cursor)) {
            return false;
        }
        cursor += TotalVolumeRemainingField.BYTE_LENGTH;
        if (!volume.parse(data, cursor)) {
            return false;
        }
        cursor += VolumeField.BYTE_LENGTH;
        if (!volumeFilledToday.parse(data, cursor)) {
            return false;
        }
        cursor += VolumeFilledTodayField.BYTE_LENGTH;
        if (!price.parse(data, cursor)) {
            return false;
        }
        cursor += PriceField.BYTE_LENGTH;
        if (!triggerPrice.parse(data, cursor)) {
            return false;
        }
        cursor += TriggerPriceField.BYTE_LENGTH;
        if (!goodTillDate.parseFrom(data, cursor, end - 164)) {
            return false;
        }
        cursor += goodTillDate.byteLength();
        if (!entryDateTime.parse(data, cursor)) {
            return false;
        }
        cursor += EntryDateTimeField.BYTE_LENGTH;
        if (!minimumFillAonVolume.parse(data, cursor)) {
            return false;
        }
        cursor += MinimumFillAonVolumeField.BYTE_LENGTH;
        if (!lastModified.parse(data, cursor)) {
            return false;
        }
        cursor += LastModifiedField.BYTE_LENGTH;
        if (!stOrderFlags.parse(data, cursor)) {
            return false;
        }
        cursor += StOrderFlagsField.BYTE_LENGTH;
        if (!branchId.parse(data, cursor)) {
            return false;
        }
        cursor += BranchIdField.BYTE_LENGTH;
        if (!traderId.parse(data, cursor)) {
            return false;
        }
        cursor += TraderIdField.BYTE_LENGTH;
        if (!brokerId.parse(data, cursor)) {
            return false;
        }
        cursor += BrokerIdField.BYTE_LENGTH;
        if (!cOrdFiller.parse(data, cursor)) {
            return false;
        }
        cursor += COrdFillerField.BYTE_LENGTH;
        if (!openClose.parse(data, cursor)) {
            return false;
        }
        cursor += OpenCloseField.BYTE_LENGTH;
        if (!settlor.parse(data, cursor)) {
            return false;
        }
        cursor += SettlorField.BYTE_LENGTH;
        if (!proClientIndicator.parse(data, cursor)) {
            return false;
        }
        cursor += ProClientIndicatorField.BYTE_LENGTH;
        if (!settlementPeriod.parse(data, cursor)) {
            return false;
        }
        cursor += SettlementPeriodField.BYTE_LENGTH;
        if (!additionalOrderFlags.parse(data, cursor)) {
            return false;
        }
        cursor += AdditionalOrderFlagsField.BYTE_LENGTH;
        if (!giveupFlag.parse(data, cursor)) {
            return false;
        }
        cursor += GiveupFlagField.BYTE_LENGTH;
        if (!reference.parse(data, cursor)) {
            return false;
        }
        cursor += ReferenceField.BYTE_LENGTH;
        if (!nnfField.parse(data, cursor)) {
            return false;
        }
        cursor += NnfFieldField.BYTE_LENGTH;
        if (!mktReplay.parse(data, cursor)) {
            return false;
        }
        cursor += MktReplayField.BYTE_LENGTH;
        if (!echoBack.parse(data, cursor)) {
            return false;
        }
        cursor += EchoBackField.BYTE_LENGTH;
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
        cursor = participantType.encode(data, cursor);
        if (buffer != null && buffer.length >= 2) {
            System.arraycopy(buffer, 1, data, cursor, 1); // padding
        } else {
            Arrays.fill(data, cursor, cursor + 1, (byte) 0); // padding
        }
        cursor += 1;
        cursor = competitorPeriod.encode(data, cursor);
        cursor = solicitorPeriod.encode(data, cursor);
        cursor = modifiedCancelledBy.encode(data, cursor);
        if (buffer != null && buffer.length >= 8) {
            System.arraycopy(buffer, 7, data, cursor, 1); // padding
        } else {
            Arrays.fill(data, cursor, cursor + 1, (byte) 0); // padding
        }
        cursor += 1;
        cursor = reasonCode.encode(data, cursor);
        if (buffer != null && buffer.length >= 14) {
            System.arraycopy(buffer, 10, data, cursor, 4); // padding
        } else {
            Arrays.fill(data, cursor, cursor + 4, (byte) 0); // padding
        }
        cursor += 4;
        cursor = tokenNo.encode(data, cursor);
        cursor = contractDesc.encode(data, cursor);
        cursor = counterPartyBrokerId.encode(data, cursor);
        if (buffer != null && buffer.length >= 54) {
            System.arraycopy(buffer, 51, data, cursor, 3); // padding
        } else {
            Arrays.fill(data, cursor, cursor + 3, (byte) 0); // padding
        }
        cursor += 3;
        cursor = closeoutFlag.encode(data, cursor);
        if (buffer != null && buffer.length >= 56) {
            System.arraycopy(buffer, 55, data, cursor, 1); // padding
        } else {
            Arrays.fill(data, cursor, cursor + 1, (byte) 0); // padding
        }
        cursor += 1;
        cursor = orderType.encode(data, cursor);
        cursor = orderNumber.encode(data, cursor);
        cursor = accountNumber.encode(data, cursor);
        cursor = bookType.encode(data, cursor);
        cursor = buySellIndicator.encode(data, cursor);
        cursor = disclosedVolume.encode(data, cursor);
        cursor = disclosedVolumeRemaining.encode(data, cursor);
        cursor = totalVolumeRemaining.encode(data, cursor);
        cursor = volume.encode(data, cursor);
        cursor = volumeFilledToday.encode(data, cursor);
        cursor = price.encode(data, cursor);
        cursor = triggerPrice.encode(data, cursor);
        cursor = goodTillDate.encode(data, cursor);
        cursor = entryDateTime.encode(data, cursor);
        cursor = minimumFillAonVolume.encode(data, cursor);
        cursor = lastModified.encode(data, cursor);
        cursor = stOrderFlags.encode(data, cursor);
        cursor = branchId.encode(data, cursor);
        cursor = traderId.encode(data, cursor);
        cursor = brokerId.encode(data, cursor);
        cursor = cOrdFiller.encode(data, cursor);
        cursor = openClose.encode(data, cursor);
        cursor = settlor.encode(data, cursor);
        cursor = proClientIndicator.encode(data, cursor);
        cursor = settlementPeriod.encode(data, cursor);
        cursor = additionalOrderFlags.encode(data, cursor);
        cursor = giveupFlag.encode(data, cursor);
        cursor = reference.encode(data, cursor);
        cursor = nnfField.encode(data, cursor);
        cursor = mktReplay.encode(data, cursor);
        cursor = echoBack.encode(data, cursor);
        cursor = lastActivityReference.encode(data, cursor);
        if (buffer != null && buffer.length >= 276) {
            System.arraycopy(buffer, 224, data, cursor, 52); // padding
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
        contractDesc.clear();
        goodTillDate.clear();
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
     * Returns a copy of the bytes this entry was decoded from.
     *
     * <p>A failed decode leaves behind the partial range that was available, which is what a diagnostic needs to see.</p>
     *
     * @return the entry bytes, or empty when no decode has been attempted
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
            case "ParticipantType" -> Optional.of(participantType);
            case "CompetitorPeriod" -> Optional.of(competitorPeriod);
            case "SolicitorPeriod" -> Optional.of(solicitorPeriod);
            case "ModifiedCancelledBy" -> Optional.of(modifiedCancelledBy);
            case "ReasonCode" -> Optional.of(reasonCode);
            case "TokenNo" -> Optional.of(tokenNo);
            case "CounterPartyBrokerId" -> Optional.of(counterPartyBrokerId);
            case "CloseoutFlag" -> Optional.of(closeoutFlag);
            case "OrderType" -> Optional.of(orderType);
            case "OrderNumber" -> Optional.of(orderNumber);
            case "AccountNumber" -> Optional.of(accountNumber);
            case "BookType" -> Optional.of(bookType);
            case "BuySellIndicator" -> Optional.of(buySellIndicator);
            case "DisclosedVolume" -> Optional.of(disclosedVolume);
            case "DisclosedVolumeRemaining" -> Optional.of(disclosedVolumeRemaining);
            case "TotalVolumeRemaining" -> Optional.of(totalVolumeRemaining);
            case "Volume" -> Optional.of(volume);
            case "VolumeFilledToday" -> Optional.of(volumeFilledToday);
            case "Price" -> Optional.of(price);
            case "TriggerPrice" -> Optional.of(triggerPrice);
            case "EntryDateTime" -> Optional.of(entryDateTime);
            case "MinimumFillAonVolume" -> Optional.of(minimumFillAonVolume);
            case "LastModified" -> Optional.of(lastModified);
            case "StOrderFlags" -> Optional.of(stOrderFlags);
            case "BranchId" -> Optional.of(branchId);
            case "TraderId" -> Optional.of(traderId);
            case "BrokerId" -> Optional.of(brokerId);
            case "COrdFiller" -> Optional.of(cOrdFiller);
            case "OpenClose" -> Optional.of(openClose);
            case "Settlor" -> Optional.of(settlor);
            case "ProClientIndicator" -> Optional.of(proClientIndicator);
            case "SettlementPeriod" -> Optional.of(settlementPeriod);
            case "AdditionalOrderFlags" -> Optional.of(additionalOrderFlags);
            case "GiveupFlag" -> Optional.of(giveupFlag);
            case "Reference" -> Optional.of(reference);
            case "NnfField" -> Optional.of(nnfField);
            case "MktReplay" -> Optional.of(mktReplay);
            case "EchoBack" -> Optional.of(echoBack);
            case "LastActivityReference" -> Optional.of(lastActivityReference);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(GroupEntry other) {
        if (!(other instanceof OrderEntryBody message)) {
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
     * Appends this entry's formatted representation.
     *
     * <p>The identifier form renders the entry name alone, which is what a debugger label or a log line tracking message flow needs. The compact form adds every field on the same line, and the default form indents one field per line.</p>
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
        if (!(other instanceof OrderEntryBody message)) {
            return false;
        }
        return fields.equals(message.fields) && goodTillDate.equals(message.goodTillDate);
    }

    @Override
    public int hashCode() {
        return Objects.hash(fields, goodTillDate);
    }
}
